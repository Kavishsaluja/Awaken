"""Capture actual native 9.0 launcher screens after passing device checks; disposable AVD only."""
import os,time,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','650')
from citadel_device_checks import adb,root
shots=root/'validation/monochrome9/screens';shots.mkdir(parents=True,exist_ok=True)
def tree():
 for attempt in range(6):
  result=adb(['shell','uiautomator','dump','--compressed','/sdcard/awaken-native-ui.xml'])
  if 'UI hierchary dumped' in result or 'UI hierarchy dumped' in result:return ET.fromstring(adb(['shell','cat','/sdcard/awaken-native-ui.xml']))
  time.sleep(1)
 raise RuntimeError('No fresh UI hierarchy: '+result)
def clear_system_ui_dialog():
 current=tree()
 if any("System UI" in n.get('text','') for n in current.iter('node')):
  wait=next((n for n in current.iter('node') if n.get('resource-id')=='android:id/aerr_wait'),None)
  if wait is None:raise AssertionError('Observed System UI dialog without Wait control')
  a,b,c,d=map(int,re.findall(r'\d+',wait.get('bounds')))
  adb(['shell','input','tap',str((a+c)//2),str((b+d)//2)]);time.sleep(2)
  assert not any("System UI" in n.get('text','') for n in tree().iter('node'))
def tap(name):
 nodes=[n for n in tree().iter('node') if name.casefold() in [n.get('content-desc','').casefold(),n.get('text','').casefold()]]
 if not nodes:raise AssertionError('Native control unavailable: '+name)
 x1,y1,x2,y2=map(int,re.findall(r'\d+',nodes[0].get('bounds')));assert x2>x1 and y2>y1
 adb(['shell','input','tap',str((x1+x2)//2),str((y1+y2)//2)]);time.sleep(.7)
def page(name):
 adb(['shell','am','start','-W','-n','app.awaken.rpg/.LauncherActivity','--es','page',name]);time.sleep(1.2)
def shot(name):
 adb(['exec-out','screencap','-p'],output=shots/(name+'.png'));print('Captured '+name,flush=True)
clear_system_ui_dialog()
print(adb(['shell','am','instrument','-w','app.awaken.tests/app.awaken.tests.CaptureSetup']),flush=True)
page('home')
if any(n.get('text','').casefold()=='enter awaken' for n in tree().iter('node')):tap('Enter Awaken')
tap('Show Sanctuary');shot('home');tap('Show Today');shot('today');tap('Show Sanctuary')
page('apps');shot('app-vault')
n=next(n for n in tree().iter('node') if n.get('content-desc')=='Open Files')
x1,y1,x2,y2=map(int,re.findall(r'\d+',n.get('bounds')));x,y=(x1+x2)//2,(y1+y2)//2
adb(['shell','input','swipe',str(x),str(y),str(x),str(y),'750']);time.sleep(1)
assert any(n.get('content-desc')=='Close app focus' for n in tree().iter('node'))
shot('app-focus');tap('Close app focus')
for p in ['quests','profile','settings']:page(p);shot(p)
page('home')
