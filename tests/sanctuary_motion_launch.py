"""Touch a dock app with animation enabled and verify the external Activity plus Home return."""
import os,time,re,xml.etree.ElementTree as ET
os.environ.setdefault('AWAKEN_QA_SEQUENCE','800')
from citadel_device_checks import adb,root
if os.environ.get('AWAKEN_QA_PREINSTALLED')!='1':print(adb(['install','-r',root/'build/instrumentation/tests.apk']),flush=True)
print(adb(['shell','am','instrument','-w','-e','motion','true','app.awaken.tests/app.awaken.tests.LaunchProbeSetup']),flush=True)
adb(['shell','input','keyevent','3']);time.sleep(2)
for attempt in range(4):
 result=adb(['shell','uiautomator','dump','--compressed','/sdcard/awaken-motion-launch.xml'])
 if 'UI hierchary dumped' in result or 'UI hierarchy dumped' in result:break
else:raise AssertionError('No idle native hierarchy: '+result)
tree=ET.fromstring(adb(['shell','cat','/sdcard/awaken-motion-launch.xml']))
node=next(n for n in tree.iter('node') if n.get('content-desc')=='Open Probe Beta')
x1,y1,x2,y2=map(int,re.findall(r'\d+',node.get('bounds')));adb(['shell','input','tap',str((x1+x2)//2),str((y1+y2)//2)]);time.sleep(2)
state=adb(['shell','dumpsys','activity','activities']);assert any('app.awaken.launchprobe/.ProbeBeta' in l for l in state.splitlines() if 'mResumedActivity' in l),state
adb(['shell','input','keyevent','3']);time.sleep(1)
state=adb(['shell','dumpsys','activity','activities']);assert any('app.awaken.rpg/.LauncherActivity' in l for l in state.splitlines() if 'mResumedActivity' in l),state
(root/os.environ.get('AWAKEN_QA_LOG','validation/sanctuary')/'motion-launch.txt').write_text('PASS motion enabled: native touch launched external Probe Beta; hardware Home returned to Awaken. Native transition request exercised; visual frame pacing was not measured.\n')
print('MOTION-ENABLED EXTERNAL LAUNCH PASSED',flush=True)
