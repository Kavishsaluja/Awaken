"""Disposable emulator queue: actual native visual navigation checks, not a web mockup."""
import pathlib,json,time,os
root=pathlib.Path(__file__).resolve().parents[1]
out=root/os.environ.get('AWAKEN_QA_DIR','build/citadel-device')
log=root/'validation/citadel';log.mkdir(exist_ok=True,parents=True)
seq=int(os.environ.get('AWAKEN_QA_SEQUENCE','1'))
def adb(args,timeout=180,output=None):
 global seq
 p=out/f'cmd-{seq:03}.json';seq+=1
 data={'args':list(map(str,args)),'timeout':timeout}
 if output:data['output']=str(output)
 p.write_text(json.dumps(data));deadline=time.time()+timeout+30
 while not p.with_suffix('.result.json').exists():
  if time.time()>deadline:raise TimeoutError(str(args))
  time.sleep(.4)
 r=json.loads(p.with_suffix('.result.json').read_text())
 if r.get('error') or r.get('code')!=0:raise RuntimeError(str(r))
 return r.get('text','')
def instrument(name,file,timeout=240):
 text=adb(['shell','am','instrument','-w','app.awaken.tests/'+name],timeout)
 (log/file).write_text(text);print(text,flush=True)
 if any(code in text for code in ['FAILED','FAILURES','INSTRUMENTATION_FAILED','INSTRUMENTATION_ABORTED','INSTRUMENTATION_RESULT: shortMsg=']) or not any(code in text for code in ['PASS','ALL ']):raise AssertionError(text)
if __name__=='__main__':
 for file in [root/'out/Awaken.apk',root/'build/instrumentation/tests.apk']:print(adb(['install','-r',file]),flush=True)
 adb(['shell','pm','grant','app.awaken.rpg','android.permission.CAMERA'])
 instrument('app.awaken.tests.CitadelUiChecks','orb-focus-grid.txt')
 instrument('app.awaken.tests.ReferenceUiChecks','reference-navigation.txt')
 instrument('app.awaken.rpg.ExerciseArchiveChecks','exercise-library.txt')
 instrument('app.awaken.tests.Regression','database.txt')
 print('CITADEL NATIVE UI CHECKS PASSED',flush=True)
