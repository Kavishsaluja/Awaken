"""Continue native checks after the separately recorded 7-to-8 update checks."""
import os,re,xml.etree.ElementTree as ET
import citadel_device_checks as d
d.log=d.root/'validation/system8'
print(d.adb(['install','-r',d.root/'build/probe/probe.apk']),flush=True)
d.adb(['shell','cmd','package','set-home-activity','app.awaken.rpg/.LauncherActivity'])
d.adb(['shell','input','keyevent','224']);d.adb(['shell','wm','dismiss-keyguard']);d.adb(['shell','settings','put','global','animator_duration_scale','1'])
w=d.adb(['shell','dumpsys','window','windows'])
if 'Application Not Responding: com.android.systemui' in w:
 d.adb(['shell','uiautomator','dump','--compressed','/sdcard/system-setup.xml'])
 for node in ET.fromstring(d.adb(['shell','cat','/sdcard/system-setup.xml'])).iter('node'):
  if node.get('resource-id')=='android:id/aerr_wait':
   a,b,c,e=map(int,re.findall(r'\d+',node.get('bounds')));d.adb(['shell','input','tap',str((a+c)//2),str((b+e)//2)]);break
for name,file in [('app.awaken.tests.Regression','database.txt'),('app.awaken.rpg.DailyPlanChecks','daily-plan.txt'),('app.awaken.rpg.PreviewChecks','previews.txt'),('app.awaken.rpg.SetupUiChecks','setup-ui.txt'),('app.awaken.tests.SingleDrawerChecks','single-drawer.txt'),('app.awaken.rpg.SystemExperienceChecks','system-experience.txt'),('app.awaken.tests.ReferenceUiChecks','navigation.txt'),('app.awaken.tests.SanctuaryUiChecks','home-gestures.txt')]:d.instrument(name,file,360)
print('SYSTEM 8 NATIVE UI / DATA CHECKS PASSED',flush=True)
