"""Real Flask /chat contracts, with model/network mocked and a throwaway brain copy."""
from pathlib import Path
import argparse,ast,importlib.util,json,os,shutil,sys,tempfile,types
from unittest.mock import patch

def check(source):
    with tempfile.TemporaryDirectory(prefix='L2 brain API ') as temp:
        root=Path(temp)/'brain'
        shutil.copytree(source,root,ignore=shutil.ignore_patterns('.env','memory','player-address','*.log','__pycache__'))
        sys.path.insert(0,str(root))
        import flask
        calls=[]
        replies={'AMBIENT':'WTS Blue Wolf Boots 15.4k Adena, ghé Giran nhé.',
                 'TRADE':'Tui mua Soulshot D, bạn bán thì nhắn giá nhé.',
                 'WHISPER':'Bạn cứ đi trước, tui theo sau nhé.',
                 'PARTY':'Bạn giữ quái, tui đánh phụ nhé.',
                 'SHOUT':'Có ai đang ở Giran không bạn?',
                 'SAY':'Bạn cần tìm đội hả, tui chỉ cách nhé.'}
        class FakeOpenAI:
            def __init__(self,*args,**kwargs):
                self.base_url=kwargs.get('base_url','');self.chat=types.SimpleNamespace(completions=types.SimpleNamespace(create=self.create))
            def create(self,**kwargs):
                calls.append(kwargs)
                mode=flask.request.headers.get('X-Mode','WHISPER') if flask.has_request_context() else 'WHISPER'
                return types.SimpleNamespace(choices=[types.SimpleNamespace(message=types.SimpleNamespace(content=replies[mode]))])
        openai=types.ModuleType('openai');openai.OpenAI=FakeOpenAI;sys.modules['openai']=openai
        dotenv=types.ModuleType('dotenv');dotenv.load_dotenv=lambda *a,**k:False;sys.modules['dotenv']=dotenv
        with patch.dict(os.environ,{'PROVIDER':'ollama','MODEL':'gemma3:12b','BRAIN_OLLAMA_KEEP_WARM':'0'}),patch('urllib.request.urlopen',side_effect=OSError('network disabled in test')):
            spec=importlib.util.spec_from_file_location('route_under_test',root/'fpc_brain.py');brain=importlib.util.module_from_spec(spec);spec.loader.exec_module(brain)
            for mode, question in [('WHISPER', 'Sao bật GM xong nhân vật bị tàng hình?'),
                                   ('PARTY', 'tren dau co chu invisble'),
                                   ('SAY', 'lệnh hiện hình là gì?'),
                                   ('SHOUT', 'tắt Invisible sao vậy')]:
                response = brain.app.test_client().post('/chat', data=question, headers={
                    'X-FPC': 'GuideQA', 'X-Mode': mode, 'X-Player': 'QA_Alice', 'X-Human': 'true'})
                body = response.get_data(as_text=True)
                assert response.status_code == 200 and '//vis' in body and 'quyền GM' in body and len(body) <= 300, body
            assert not calls, 'GM guidance should not require model inference'
            for message in ('//vis', '//invis', 'boss tàng hình sao đánh?', 'skill tàng hình là gì?'):
                assert not brain.guide_support.asks_about_visibility(brain.guide_support.fold(message))
            brain.guide_support.answer=lambda *a,**k:None
            brain.trade_reply=lambda *a,**k:None
            brain.casual_chat=lambda *a,**k:None
            brain.news_vi.direct=lambda *a,**k:None
            brain.news_vi.ambient=lambda *a,**k:None
            brain.news_vi.question=lambda *a,**k:False
            brain.news_vi.request_refresh=lambda *a,**k:None
            if hasattr(brain.news_vi,'instruction'):brain.news_vi.instruction=lambda *a,**k:''
            brain.public_line_problem=lambda *a,**k:None
            address=brain.address_vi;address.ROOT=root/'player-address';address.ROOT.mkdir()
            (address.ROOT/'alice.json').write_text(json.dumps({'name':'QA_Alice','address':'ba'}),encoding='utf-8')
            (address.ROOT/'bob.json').write_text(json.dumps({'name':'QA_Bob','address':'ong'}),encoding='utf-8')
            address._loaded=0;address._names={}
            for mode in ('WHISPER','PARTY','SAY','SHOUT','TRADE','AMBIENT'):
                response=brain.app.test_client().post('/chat',data='' if mode=='AMBIENT' else 'Chuyện hôm nay sao rồi?',headers={'X-FPC':'RouteQA_'+mode,'X-Mode':mode,'X-Player':'QA_Alice','X-Human':'true'},content_type='text/plain; charset=utf-8')
                body=response.get_data(as_text=True)
                assert response.status_code==200 and body,(mode,response.status_code,body)
                assert 'ông/bà' not in body,(mode,body)
                if mode in ('WHISPER','PARTY'):assert 'bà' in body,(mode,body)
            assert len(calls)>=6,'Route bypassed the real call_llm wrapper'
            # Old callers remain compatible; public speech must not inherit personal gender.
            assert address.apply('Chào bạn.','QA_Bob')=='Chào ông.'
            assert address.apply('Chào ông/bà.','QA_Alice','AMBIENT')=='Chào bạn.'
            assert 'bà' in address.instruction('QA_Alice','WHISPER')
            # Exercise the real startup block without opening a listener or spawning a model.
            import ollama_endpoint
            started=[]
            main=next(n for n in ast.parse((root/'fpc_brain.py').read_text(encoding='utf-8-sig')).body if isinstance(n,ast.If) and isinstance(n.test,ast.Compare) and isinstance(n.test.left,ast.Name) and n.test.left.id=='__name__')
            with patch.object(ollama_endpoint,'start_local_ollama',return_value='http://127.0.0.1:11434/v1'),patch.object(brain.threading.Thread,'start',return_value=None),patch.object(brain.app,'run',side_effect=lambda **kw:started.append(kw)):
                exec(compile(ast.fix_missing_locations(ast.Module(body=main.body,type_ignores=[])),'real-brain-startup','exec'),brain.__dict__)
            assert started and started[0]['port']==15444
            assert str(brain.client.base_url).rstrip('/')==brain._cfg['base_url']=='http://127.0.0.1:11434/v1'
        return {'passed':True,'real_flask_modes':list(replies),'model_calls_mocked':len(calls),'gender_and_public_mode':True,'startup_block':True,'network_and_player_memory_untouched':True}

if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('--brain',required=True);parser.add_argument('--report',required=True);args=parser.parse_args()
    result=check(Path(args.brain));Path(args.report).write_text(json.dumps(result,indent=2),encoding='utf-8');print(json.dumps(result))
