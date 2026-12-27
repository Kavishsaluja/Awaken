"""Only for the disposable monochrome emulator: actual update, data, UI and model checks."""
import sys,time,re,xml.etree.ElementTree as ET
import citadel_device_checks as d
d.log=d.root/'validation/monochrome9';d.log.mkdir(parents=True,exist_ok=True)
def clear_framework_dialog():
 w=d.adb(['shell','dumpsys','window','windows'])
 if 'Application Not Responding: com.android.systemui' not in w:return
 for i in range(4):
  result=d.adb(['shell','uiautomator','dump','--compressed','/sdcard/framework.xml'])
  if 'dumped' in result:break
 else:raise RuntimeError('No fresh native System UI hierarchy')
 root=ET.fromstring(d.adb(['shell','cat','/sdcard/framework.xml']))
 n=next(n for n in root.iter('node') if n.get('resource-id')=='android:id/aerr_wait')
 a,b,c,e=map(int,re.findall(r'\d+',n.get('bounds')));d.adb(['shell','input','tap',str((a+c)//2),str((b+e)//2)])
for f in [d.root/'../../baseline-monochrome/Awaken.apk',d.root/'build/instrumentation/tests.apk']:print(d.adb(['install','-r',f]),flush=True)
d.instrument('app.awaken.tests.UpgradeSeed','upgrade-xp-seed.txt')
for name,file in [('app.awaken.rpg.MotionUpgrade','upgrade-goal-seed.txt'),('app.awaken.rpg.SystemUpgrade','upgrade-plan-seed.txt'),('app.awaken.rpg.MonochromeUpgrade','upgrade-history-seed.txt')]:
 t=d.adb(['shell','am','instrument','-w','-e','mode','seed','app.awaken.tests/'+name],240);(d.log/file).write_text(t);print(t,flush=True);assert 'PASS' in t and 'FAILED' not in t
print(d.adb(['install','-r',d.root/'out/Awaken.apk']),flush=True)
for name,file in [('app.awaken.rpg.MonochromeUpgrade','upgrade-8-to-9-history.txt'),('app.awaken.rpg.MotionUpgrade','upgrade-8-to-9-goals.txt'),('app.awaken.rpg.SystemUpgrade','upgrade-8-to-9-plan.txt')]:d.instrument(name,file,240)
print(d.adb(['install','-r',d.root/'build/probe/probe.apk']),flush=True)
d.adb(['shell','cmd','package','set-home-activity','app.awaken.rpg/.LauncherActivity']);d.adb(['shell','input','keyevent','224']);d.adb(['shell','wm','dismiss-keyguard']);clear_framework_dialog()
for name,file in [('app.awaken.tests.Regression','database.txt'),('app.awaken.rpg.DailyPlanChecks','daily-plan.txt'),('app.awaken.rpg.FormStorageChecks','form-transactions.txt'),('app.awaken.rpg.QuickSetupChecks','quick-setup.txt'),('app.awaken.rpg.SetupUiChecks','optional-profile.txt'),('app.awaken.rpg.MonochromeChecks','vault-and-gate.txt'),('app.awaken.rpg.PreviewChecks','previews.txt'),('app.awaken.tests.ReferenceUiChecks','navigation.txt'),('app.awaken.tests.SanctuaryUiChecks','home-gestures.txt'),('app.awaken.rpg.SystemExperienceChecks','system-experience.txt')]:d.instrument(name,file,360)
d.instrument('app.awaken.rpg.ModelBufferChecks','model-buffer.txt',400)
print('MONOCHROME 9 UPDATE / DATA / NATIVE UI / MODEL CHECKS PASSED',flush=True)
