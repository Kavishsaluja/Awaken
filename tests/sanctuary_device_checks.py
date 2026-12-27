"""Awaken 6.1 native release checks. Run against a disposable device_runner queue."""
import os,time,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','300')
import citadel_device_checks as d
from pathlib import Path
log=d.root/'validation/sanctuary';log.mkdir(parents=True,exist_ok=True);d.log=log
# The software emulator can expose its own System UI ANR after cold boot; do not hide app failures.
d.adb(['shell','input','keyevent','224']);d.adb(['shell','wm','dismiss-keyguard'])
window=d.adb(['shell','dumpsys','window','windows'])
if 'Application Not Responding: com.android.systemui' in window:
 d.adb(['shell','uiautomator','dump','/sdcard/awaken-setup.xml'])
 for node in ET.fromstring(d.adb(['shell','cat','/sdcard/awaken-setup.xml'])).iter('node'):
  if node.get('resource-id')=='android:id/aerr_wait':
   x1,y1,x2,y2=map(int,re.findall(r'\d+',node.get('bounds')));d.adb(['shell','input','tap',str((x1+x2)//2),str((y1+y2)//2)]);break
for file in [d.root/'out/Awaken.apk',d.root/'build/instrumentation/tests.apk']:print(d.adb(['install','-r',file]),flush=True)
d.adb(['shell','cmd','package','set-home-activity','app.awaken.rpg/.LauncherActivity'])
d.instrument('app.awaken.tests.CitadelUiChecks','sphere-focus-grid.txt')
d.instrument('app.awaken.tests.SanctuaryUiChecks','home-gestures.txt')
d.instrument('app.awaken.tests.ReferenceUiChecks','navigation.txt')
d.instrument('app.awaken.tests.Regression','database.txt')
try:
 d.adb(['shell','wm','size','360x640']);d.adb(['shell','wm','density','160']);d.adb(['shell','settings','put','system','font_scale','1.3']);time.sleep(3)
 result=d.adb(['shell','am','instrument','-w','-e','compact','true','app.awaken.tests/app.awaken.tests.ReferenceUiChecks'],240)
 (log/'compact-home.txt').write_text(result);print(result,flush=True);assert 'COMPACT HOME VISIBILITY CHECKS' in result and 'FAILED' not in result,result
 d.instrument('app.awaken.tests.SanctuaryUiChecks','compact-home-gestures.txt')
 d.adb(['shell','am','start','-W','-n','app.awaken.rpg/.LauncherActivity','--es','page','home']);time.sleep(2)
 (log/'screens').mkdir(exist_ok=True);d.adb(['exec-out','screencap','-p'],output=log/'screens/compact-sanctuary.png')
finally:
 d.adb(['shell','settings','put','system','font_scale','1.0']);d.adb(['shell','wm','size','reset']);d.adb(['shell','wm','density','reset'])
print('SANCTUARY NATIVE RELEASE CHECKS PASSED',flush=True)
