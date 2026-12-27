"""Native Awaken 7.0 checks on a disposable emulator, using the same file queue as previous releases."""
import os,sys,time,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','1')
import citadel_device_checks as d
from pathlib import Path
log=d.root/'validation/routine';log.mkdir(parents=True,exist_ok=True);d.log=log
for file in [d.root/'../../routine-input/Awaken.apk',d.root/'build/instrumentation/tests.apk']:
 print(d.adb(['install','-r',file]),flush=True)
d.instrument('app.awaken.tests.UpgradeSeed','upgrade-xp-seed.txt')
seed=d.adb(['shell','am','instrument','-w','-e','mode','seed','app.awaken.tests/app.awaken.rpg.MotionUpgrade']);(log/'upgrade-objective-seed.txt').write_text(seed);print(seed,flush=True);assert 'PASS motion update seed' in seed
print(d.adb(['install','-r',d.root/'out/Awaken.apk']),flush=True)
d.instrument('app.awaken.tests.UpgradeCheck','upgrade-6.1-to-7-xp.txt')
d.instrument('app.awaken.rpg.MotionUpgrade','upgrade-6.1-to-7-objectives.txt')
print(d.adb(['install','-r',d.root/'build/probe/probe.apk']),flush=True)
d.adb(['shell','cmd','package','set-home-activity','app.awaken.rpg/.LauncherActivity'])
d.adb(['shell','input','keyevent','224']);d.adb(['shell','wm','dismiss-keyguard'])
w=d.adb(['shell','dumpsys','window','windows'])
if 'Application Not Responding: com.android.systemui' in w:
 d.adb(['shell','uiautomator','dump','--compressed','/sdcard/routine-setup.xml'])
 for node in ET.fromstring(d.adb(['shell','cat','/sdcard/routine-setup.xml'])).iter('node'):
  if node.get('resource-id')=='android:id/aerr_wait':
   a,b,c,e=map(int,re.findall(r'\d+',node.get('bounds')));d.adb(['shell','input','tap',str((a+c)//2),str((b+e)//2)]);break
for name,file in [('app.awaken.tests.Regression','database.txt'),('app.awaken.rpg.DailyPlanChecks','daily-plan.txt'),('app.awaken.rpg.PreviewChecks','previews.txt')]:d.instrument(name,file,300)
print('ROUTINE DATA / DEMO CHECKS PASSED',flush=True)
