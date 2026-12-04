"""Resolve only the two bundled loopback ports; explicit/custom addresses always win."""
import os
import shutil
import subprocess
import urllib.request
from pathlib import Path
from urllib.parse import urlsplit

def normalize(value):
    value=value.strip().rstrip('/')
    if '://' not in value:value='http://'+value
    return value if value.endswith('/v1') else value+'/v1'

def available(base):
    try:
        with urllib.request.urlopen(base.removesuffix('/v1')+'/api/tags',timeout=1) as response:
            return response.status==200
    except Exception:
        return False

def resolve_ollama_endpoint(default,env=None,probe=None):
    env=os.environ if env is None else env
    for key in ('OLLAMA_URL','OLLAMA_HOST'):
        if env.get(key,'').strip():return normalize(env[key])
    base=normalize(default);parts=urlsplit(base)
    if parts.hostname not in ('127.0.0.1','localhost') or parts.port not in (11434,11444):return base
    probe=available if probe is None else probe
    other='http://127.0.0.1:'+('11434' if parts.port==11444 else '11444')+'/v1'
    for candidate in (base,other):
        if probe(candidate):return candidate
    return base

def start_local_ollama(default,root,env=None,probe=None,popen=None,find_exe=None):
    """Start an installed local server when using bundled defaults; never pull a model."""
    env=dict(os.environ if env is None else env)
    probe=available if probe is None else probe
    base=resolve_ollama_endpoint(default,env,probe)
    if any(env.get(k,'').strip() for k in ('OLLAMA_URL','OLLAMA_HOST')) or probe(base):
        return base
    parts=urlsplit(base)
    if parts.hostname not in ('127.0.0.1','localhost') or parts.port not in (11434,11444):
        return base
    root=Path(root)
    candidates=[root/'runtime/ollama/ollama.exe']
    installed=(find_exe or shutil.which)('ollama.exe')
    if installed:candidates.append(Path(installed))
    if env.get('LOCALAPPDATA'):
        candidates.append(Path(env['LOCALAPPDATA'])/'Programs/Ollama/ollama.exe')
    executable=next((p for p in candidates if p.is_file()),None)
    if executable is None:return base
    child_env=env.copy();child_env['OLLAMA_HOST']='127.0.0.1:11434'
    child_env['OLLAMA_NO_CLOUD']='1'
    models=root/'runtime/ollama/models'
    if models.is_dir() and not child_env.get('OLLAMA_MODELS'):child_env['OLLAMA_MODELS']=str(models)
    logs=root/'brain';logs.mkdir(parents=True,exist_ok=True)
    try:
        with (logs/'ollama-auto.log').open('ab') as out,(logs/'ollama-auto-error.log').open('ab') as err:
            (popen or subprocess.Popen)([str(executable),'serve'],cwd=str(logs),env=child_env,
                stdin=subprocess.DEVNULL,stdout=out,stderr=err,
                creationflags=getattr(subprocess,'CREATE_NO_WINDOW',0))
        return 'http://127.0.0.1:11434/v1'
    except OSError:
        return base
