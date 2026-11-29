from pathlib import Path
import importlib.util,sys
root=Path(sys.argv[1]).resolve();spec=importlib.util.spec_from_file_location('config_server',root/'launcher/config_server.py');m=importlib.util.module_from_spec(spec);spec.loader.exec_module(m)
m.ROOT=root;m.GAME=root/'game';m.PORT=int(sys.argv[2]);m.TOKEN='isolated-buff-test'
m.app.run(host='127.0.0.1',port=m.PORT,threaded=True,use_reloader=False)
