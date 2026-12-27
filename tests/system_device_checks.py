"""Awaken 8 native release checks on a disposable emulator. Not for a user phone."""
import os,time,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','1')
import citadel_device_checks as d
d.log=d.root/'validation/system8';d.log.mkdir(parents=True,exist_ok=True)
end=time.time()+220
while not (d.out/'ready').exists():
 if time.time()>end:raise TimeoutError('Emulator boot')
 time.sleep(2)
for f in [d.root/'../../recovery/Awaken.apk',d.root/'build/instrumentation/tests.apk']:print(d.adb(['install','-r',f]),flush=True)
d.instrument('app.awaken.tests.UpgradeSeed','upgrade-xp-seed.txt')
for name,file in [('app.awaken.rpg.MotionUpgrade','upgrade-objective-seed.txt'),('app.awaken.rpg.SystemUpgrade','upgrade-plan-seed.txt')]:
 text=d.adb(['shell','am','instrument','-w','-e','mode','seed','app.awaken.tests/'+name]);(d.log/file).write_text(text);print(text,flush=True);assert 'PASS' in text and 'FAILED' not in text
print(d.adb(['install','-r',d.root/'out/Awaken.apk']),flush=True)
for name,file in [('app.awaken.tests.UpgradeCheck','upgrade-7-to-8-xp.txt'),('app.awaken.rpg.MotionUpgrade','upgrade-7-to-8-objectives.txt'),('app.awaken.rpg.SystemUpgrade','upgrade-7-to-8-plan.txt')]:d.instrument(name,file)
print(d.adb(['install','-r',d.root/'build/probe/probe.apk']),flush=True)
d.adb(['shell','cmd','package','set-home-activity','app.awaken.rpg/.LauncherActivity'])
d.adb(['shell','input','keyevent','224']);d.adb(['shell','wm','dismiss-keyguard'])
d.adb(['shell','settings','put','global','animator_duration_scale','1'])
w=d.adb(['shell','dumpsys','window','windows'])
if 'Application Not Responding: com.android.systemui' in w:
 d.adb(['shell','uiautomator','dump','--compressed','/sdcard/system-setup.xml'])
 for node in ET.fromstring(d.adb(['shell','cat','/sdcard/system-setup.xml'])).iter('node'):
  if node.get('resource-id')=='android:id/aerr_wait':
   a,b,c,e=map(int,re.findall(r'\d+',node.get('bounds')));d.adb(['shell','input','tap',str((a+c)//2),str((b+e)//2)]);break
for name,file in [('app.awaken.tests.Regression','database.txt'),('app.awaken.rpg.DailyPlanChecks','daily-plan.txt'),('app.awaken.rpg.PreviewChecks','previews.txt'),('app.awaken.rpg.SetupUiChecks','setup-ui.txt'),('app.awaken.tests.SingleDrawerChecks','single-drawer.txt'),('app.awaken.rpg.SystemExperienceChecks','system-experience.txt'),('app.awaken.tests.ReferenceUiChecks','navigation.txt'),('app.awaken.tests.SanctuaryUiChecks','home-gestures.txt')]:d.instrument(name,file,360)
print('SYSTEM 8 UPGRADE / DATA / NATIVE UI CHECKS PASSED',flush=True)
