"""Out-of-process real default-HOME launch QA. Run only on the disposable device_runner emulator."""
import pathlib,json,time,re,os,xml.etree.ElementTree as ET
root=pathlib.Path(__file__).resolve().parents[1];out=root/os.environ.get('AWAKEN_QA_DIR','build/offline-device');counter=int(os.environ.get("AWAKEN_QA_SEQUENCE","200"));results=[]
def adb(args,timeout=90):
 global counter
 p=out/f'cmd-{counter:03}.json';counter+=1;p.write_text(json.dumps({'args':args,'timeout':timeout}));end=time.time()+timeout+10
 while not p.with_suffix('.result.json').exists():
  if time.time()>end:raise RuntimeError('Queue timeout '+str(args))
  time.sleep(.4)
 r=json.loads(p.with_suffix('.result.json').read_text())
 if r.get('error') or r.get('code')!=0:raise RuntimeError(str(r))
 return r.get('text','')
def ui():
 
 for attempt in range(6):
  result=adb(['shell','uiautomator','dump','--compressed','/sdcard/ui.xml'])
  if 'UI hierchary dumped' in result or 'UI hierarchy dumped' in result:return ET.fromstring(adb(['shell','cat','/sdcard/ui.xml']))
  time.sleep(1)
 raise RuntimeError('No fresh UI hierarchy: '+result)
def tap(label):
 tree=ui();nodes=[n for n in tree.iter('node') if n.get('content-desc')==label or n.get('text')==label]
 if not nodes:raise AssertionError('UI missing '+label)
 n=nodes[0];nums=list(map(int,re.findall(r'\d+',n.get('bounds'))));x=(nums[0]+nums[2])//2;y=(nums[1]+nums[3])//2;adb(['shell','input','tap',str(x),str(y)]);time.sleep(.8)
def home():
 adb(['shell','input','keyevent','3']);time.sleep(1);state=adb(['shell','dumpsys','activity','activities']);line=[x for x in state.splitlines() if 'mResumedActivity' in x];assert any('app.awaken.rpg/.LauncherActivity' in x for x in line),str(line)
def target(name,route):
 deadline=time.time()+15
 while time.time()<deadline:
  state=adb(['shell','dumpsys','activity','activities']);line=[x for x in state.splitlines() if 'mResumedActivity' in x]
  if any('app.awaken.launchprobe/.'+name in x for x in line):break
  time.sleep(.5)
 else:raise AssertionError(str(line))
 msg='PASS '+route+' touch → external '+name+' resumed';results.append(msg);print(msg,flush=True)
try:
 resume=os.environ.get('AWAKEN_QA_RESUME_DRAWER')=='1'
 if resume:
  results=[line for line in (out/'launch-flow-report.txt').read_text().splitlines() if line.startswith('PASS dock touch')]
  assert len(results)==2,'Two completed dock resumes are required before resuming'
 else:
  if os.environ.get('AWAKEN_QA_PREINSTALLED')!='1':
   print(adb(['install','-r',str(root/'out/Awaken.apk')]),flush=True)
   print(adb(['install','-r',str(root/'build/probe/probe.apk')]),flush=True)
   print(adb(['install','-r',str(root/'build/instrumentation/tests.apk')]),flush=True)
  print(adb(['shell','am','instrument','-w','app.awaken.tests/app.awaken.tests.LaunchProbeSetup']),flush=True)
  print(adb(['shell','cmd','package','set-home-activity','app.awaken.rpg/.LauncherActivity']),flush=True)
  adb(['shell','am','start','-a','android.intent.action.MAIN','-c','android.intent.category.HOME']);time.sleep(2);home()
 if not resume:
  for label,name in [('Probe Alpha','ProbeAlpha'),('Probe Beta','ProbeBeta')]:tap('Open '+label);target(name,'dock');home()
 for label,name in [('Probe Alpha','ProbeAlpha'),('Probe Beta','ProbeBeta')]:
  tap('Apps');tree=ui();node=next(n for n in tree.iter('node') if n.get('class')=='android.widget.EditText');bounds=list(map(int,re.findall(r'\d+',node.get('bounds'))));adb(['shell','input','tap',str((bounds[0]+bounds[2])//2),str((bounds[1]+bounds[3])//2)]);adb(['shell','input','keyevent','123']);adb(['shell','input','keyevent']+['67']*20);adb(['shell','input','text','Probe']);adb(['shell','input','keyevent','4']);tap('Open '+label);target(name,'drawer');home()
 (out/'launch-flow-report.txt').write_text('\n'.join(results)+'\n4 real external activity resumes passed. Home hardware action returned to Awaken after every launch.\n');print('ALL DEFAULT-HOME EXTERNAL LAUNCHES PASSED',flush=True)
except Exception as e:
 (out/'launch-flow-report.txt').write_text('\n'.join(results)+'\nFAILED '+repr(e));raise
