"""No model/network needed: explicit configuration and bundled port fallback regression."""
from pathlib import Path
import importlib.util
import tempfile

def check(path):
    spec=importlib.util.spec_from_file_location('endpoint_under_test',path);m=importlib.util.module_from_spec(spec);spec.loader.exec_module(m)
    a='http://127.0.0.1:11444/v1';b='http://127.0.0.1:11434/v1'
    for live,expected in [({a},a),({b},b),({a,b},a),(set(),a)]:
        assert m.resolve_ollama_endpoint(a,{},lambda p:p in live)==expected
    for key,value,expected in [('OLLAMA_URL',b,b),('OLLAMA_HOST','127.0.0.1:11434',b),('OLLAMA_URL','https://private.example/api/v1','https://private.example/api/v1')]:
        assert m.resolve_ollama_endpoint(a,{key:value},lambda p:(_ for _ in ()).throw(AssertionError('Explicit address probed')))==expected
    assert m.resolve_ollama_endpoint(a,{'OLLAMA_URL':b,'OLLAMA_HOST':'127.0.0.1:11444'},lambda p:False)==b
    for custom in ['http://127.0.0.1:22345/v1','https://private.example/v1']:
        assert m.resolve_ollama_endpoint(custom,{},lambda p:(_ for _ in ()).throw(AssertionError('Custom address replaced')))==custom
    assert m.resolve_ollama_endpoint(b,{},lambda p:p==a)==a
    with tempfile.TemporaryDirectory(prefix='L2 Ollama start ') as temp:
        root=Path(temp);exe=root/'runtime/ollama/ollama.exe';exe.parent.mkdir(parents=True);exe.touch()
        (exe.parent/'models').mkdir();calls=[]
        launch=lambda *a,**k:calls.append((a,k))
        assert m.start_local_ollama(a,root,{},lambda p:False,launch,lambda n:None)==b
        assert len(calls)==1 and calls[0][0][0]==[str(exe),'serve']
        assert calls[0][1]['env']['OLLAMA_HOST']=='127.0.0.1:11434'
        assert calls[0][1]['env']['OLLAMA_MODELS']==str(exe.parent/'models')
        calls.clear()
        assert m.start_local_ollama(a,root,{},lambda p:p==a,launch,lambda n:None)==a and not calls
        assert m.start_local_ollama(a,root,{'OLLAMA_HOST':'127.0.0.1:11444'},lambda p:False,launch,lambda n:None)==a and not calls
        assert m.start_local_ollama('https://private.example/v1',root,{},lambda p:False,launch,lambda n:None)=='https://private.example/v1' and not calls
    return {'passed':True,'cases':18,'autostart_mocked':True,'no_network_or_model':True}
if __name__=='__main__':
    print(check(Path(__file__).resolve().parents[1]/'build/overlays/Du-lieu/brain/ollama_endpoint.py'))
