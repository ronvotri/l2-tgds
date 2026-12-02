"""Exercise the real legacy route's new branch without a model, HTTP or player memory."""
import ast
from collections import deque
from types import SimpleNamespace
from pathlib import Path
def check(path):
    tree=ast.parse(Path(path).read_text(encoding='utf-8-sig'))
    branch=next(n for n in ast.walk(tree) if isinstance(n,ast.If) and isinstance(n.test,ast.Compare) and isinstance(n.test.left,ast.Name) and n.test.left.id=='mode' and any(isinstance(c,ast.Constant) and c.value=='LIVINGTRADE' for c in n.test.comparators))
    body=compile(ast.fix_missing_locations(ast.Module(body=branch.body,type_ignores=[])),'living-trade-route','exec')
    defined={n.name for n in tree.body if isinstance(n,(ast.FunctionDef,ast.AsyncFunctionDef))}
    for name in ['trade_persona','identity_note','whisper_persona','conversation_for','clean_reply','sanitize','call_llm','finalize_reply']:assert name in defined,name
    cases=[]
    class Lock:
        def __enter__(self):return self
        def __exit__(self,*args):pass
    for kind in ['AD','OFFER','REPLY']:
        history=deque();calls=[];facts='you SELL it (WTS): Blue Wolf Boots, 15.4k adena, Giran'
        def model(system,messages,*args):
            calls.append(messages[-1]['content']);return 'WTS Blue Wolf Boots 15.4k adena, Giran.'
        env=dict(request=SimpleNamespace(headers={'X-Deal':kind,'X-Player':'TestPlayer'}),mode='LIVINGTRADE',message=facts,fpc='TestBot',voice='friendly',temperature=.6,trade_persona=lambda *args:'',identity_note=lambda:'',whisper_persona=lambda *args:'',conversation_for=lambda *args:history,clean_reply=lambda s:s,sanitize=lambda s:s,call_llm=model,finalize_reply=lambda mode,s:s,_log_lock=Lock(),trade_log=deque())
        exec(body,env)
        assert len(calls)==1 and facts in calls[0]
        assert 'tiếng Việt' in calls[0] and 'price exactly' in calls[0]
        assert env['reply']=='WTS Blue Wolf Boots 15.4k adena, Giran.'
        assert (bool(env['trade_log']) if kind=='AD' else bool(history))
        cases.append(kind)
    return {'passed':True,'modes':cases,'model_mocked':True,'no_http_or_player_memory':True}
