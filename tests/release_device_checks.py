"""ONLY for the disposable device_runner emulator: reinstall baseline, update and exercise bundled models."""
import os,pathlib,time,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','600')
from citadel_device_checks import adb,instrument,root,log
# The uninstall below is confined to the disposable AVD, never a user's device.
print(adb(['uninstall','app.awaken.rpg']),flush=True)
print(adb(['install',root.parent.parent/'motion-input/Awaken.apk']),flush=True)
print(adb(['install','-r',root/'build/instrumentation/tests.apk']),flush=True)
seed=adb(['shell','am','instrument','-w','-e','mode','seed','app.awaken.tests/app.awaken.rpg.MotionUpgrade']);(log/'upgrade-seed.txt').write_text(seed);print(seed,flush=True)
assert 'PASS motion update seed' in seed,seed
print(adb(['install','-r',root/'out/Awaken.apk']),flush=True)
instrument('app.awaken.rpg.MotionUpgrade','upgrade-5-to-6.txt')
adb(['shell','pm','grant','app.awaken.rpg','android.permission.CAMERA'])
instrument('app.awaken.rpg.LocalNativeChecks','native-models-storage-audio.txt',300)
instrument('app.awaken.rpg.MotionNativeChecks','native-exercise-endpoints-audio.txt',600)
# Long software-model checks can leave the disposable emulator behind its System UI ANR dialog.
# Clear only that known OS test-device dialog; the app's own failures remain failures.
adb(['shell','input','keyevent','224']);adb(['shell','wm','dismiss-keyguard'])
for attempt in range(6):
 status=adb(['shell','uiautomator','dump','/sdcard/release-ui.xml'])
 if 'dumped' in status:break
 time.sleep(1)
if 'dumped' in status:
 tree=ET.fromstring(adb(['shell','cat','/sdcard/release-ui.xml']))
 if any(n.get('text')=="System UI isn't responding" for n in tree.iter('node')):
  for n in tree.iter('node'):
   if n.get('resource-id')=='android:id/aerr_wait':
    b=list(map(int,re.findall(r'\d+',n.get('bounds'))));adb(['shell','input','tap',str((b[0]+b[2])//2),str((b[1]+b[3])//2)]);time.sleep(2);break
instrument('app.awaken.rpg.LocalUiChecks','camera-lifecycle.txt',240)
print('RELEASE UPDATE / NATIVE MODEL / CAMERA CHECKS PASSED',flush=True)
