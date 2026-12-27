import pathlib as p,time,json,os
root=p.Path(__file__).resolve().parents[1];out=root/os.environ.get('AWAKEN_QA_DIR','build/motion28-device');seq=int(os.environ.get('AWAKEN_QA_SEQUENCE','1'))
log=root/'validation/motion';log.mkdir(parents=True,exist_ok=True)
def adb(args,timeout=180):
 global seq
 path=out/('cmd-%03d.json'%seq);seq+=1;path.write_text(json.dumps({'args':list(map(str,args)),'timeout':timeout}))
 end=time.time()+timeout+20
 while not path.with_suffix('.result.json').exists():
  if time.time()>end:raise RuntimeError('QA timeout '+str(args))
  time.sleep(.5)
 result=json.loads(path.with_suffix('.result.json').read_text());text=result.get('text','');print(text,flush=True)
 if result.get('error') or result.get('code')!=0:raise RuntimeError(str(result))
 return text
def instrument(name,filename,extra=[]):
 result=adb(['shell','am','instrument','-w']+extra+['app.awaken.tests/'+name],600 if name.endswith('MotionNativeChecks') else 240);(log/filename).write_text(result)
 if 'FAILED' in result or 'FAILURES' in result:raise AssertionError(result)
# Wait for built instrumentation, then upgrade a real installed 5.0 without wiping data.
while not (root/'build/instrumentation/tests.apk').exists():time.sleep(.5)
if not os.environ.get('AWAKEN_QA_RESUME'):
 adb(['install','-r',root.parent.parent/'motion-input/Awaken.apk'])
 adb(['install','-r',root/'build/instrumentation/tests.apk'])
 instrument('app.awaken.rpg.MotionUpgrade','upgrade-seed.txt',['-e','mode','seed'])
if not os.environ.get('AWAKEN_QA_RESUME'):
 adb(['install','-r',root/'out/Awaken.apk'])
 adb(['install','-r',root/'build/instrumentation/tests.apk'])
if os.environ.get('AWAKEN_QA_REFRESH_APP'):adb(['install','-r',root/'out/Awaken.apk'])
if os.environ.get('AWAKEN_QA_REFRESH_TESTS'):adb(['install','-r',root/'build/instrumentation/tests.apk'])
if not os.environ.get('AWAKEN_QA_RESUME'):instrument('app.awaken.rpg.MotionUpgrade','upgrade-check.txt')
adb(['shell','pm','grant','app.awaken.rpg','android.permission.CAMERA'])
if not os.environ.get('AWAKEN_QA_SKIP_NATIVE'):instrument('app.awaken.rpg.LocalNativeChecks','native-models-audio-storage.txt')
instrument('app.awaken.rpg.MotionNativeChecks','recorded-endpoints-audio.txt')
instrument('app.awaken.rpg.ExerciseArchiveChecks','exercise-archive-ui.txt')
instrument('app.awaken.rpg.LocalUiChecks','camera-lifecycle.txt')
instrument('app.awaken.tests.Regression','database-regressions.txt')
instrument('app.awaken.tests.ReferenceUiChecks','reference-ui.txt')
print('MOTION DEVICE CHECKS PASSED',flush=True)
