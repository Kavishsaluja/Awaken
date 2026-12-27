"""Native emulator screenshot QA. Requires the disposable queue runner."""
import os,time,pathlib,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','350')
from citadel_device_checks import adb,root
shots=root/'validation/citadel/screens';shots.mkdir(parents=True,exist_ok=True)
def page(name):
 adb(['shell','am','start','-W','-n','app.awaken.rpg/.LauncherActivity','--es','page',name]);time.sleep(1)
def tree():
 
 for attempt in range(6):
  result=adb(['shell','uiautomator','dump','/sdcard/ui.xml'])
  if 'UI hierchary dumped' in result or 'UI hierarchy dumped' in result:return ET.fromstring(adb(['shell','cat','/sdcard/ui.xml']))
  time.sleep(1)
 raise RuntimeError('No fresh UI hierarchy: '+result)
def tap(name,prefix=False):
 matches=[n for n in tree().iter('node') if (n.get('content-desc','').startswith(name) if prefix else name.casefold() in [n.get('text','').casefold(),n.get('content-desc','').casefold()])]
 if not matches:raise AssertionError('No native action '+name)
 bounds=list(map(int,re.findall(r'\d+',matches[0].get('bounds'))));adb(['shell','input','tap',str((bounds[0]+bounds[2])//2),str((bounds[1]+bounds[3])//2)]);time.sleep(.7)
def shot(name):
 adb(['exec-out','screencap','-p'],output=shots/(name+'.png'));print('Captured '+name,flush=True)
page('home')
if any(n.get('text','').casefold()=='enter awaken' for n in tree().iter('node')):tap('Enter Awaken')
shot('home')
page('apps')
if any(n.get('content-desc')=='Switch to grid view' for n in tree().iter('node')):tap('Switch to grid view')
shot('grid');tap('Switch to orb view');shot('orb')
current=tree();target='Focus Calculator' if any(n.get('content-desc')=='Focus Calculator' for n in current.iter('node')) else 'Focus '
tap(target,target=='Focus ')
assert any(n.get('content-desc')=='Close app focus' for n in tree().iter('node')),'App focus did not open'
shot('app-focus');tap('Close app focus')
for p in ['quests','profile','settings']:page(p);shot(p)
page('home')
