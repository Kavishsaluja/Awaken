"""Native Home visibility at 360x640dp, with 1.3x system text. Disposable AVD only."""
import os,time
os.environ.setdefault('AWAKEN_QA_SEQUENCE','650')
from citadel_device_checks import adb,instrument,root,log
for f in [root/'out/Awaken.apk',root/'build/instrumentation/tests.apk']:print(adb(['install','-r',f]),flush=True)
instrument('app.awaken.tests.CitadelUiChecks','orb-focus-grid.txt')
try:
 adb(['shell','wm','size','360x640']);adb(['shell','wm','density','160']);adb(['shell','settings','put','system','font_scale','1.3']);time.sleep(3)
 text=adb(['shell','am','instrument','-w','-e','compact','true','app.awaken.tests/app.awaken.tests.ReferenceUiChecks'],240);(log/'compact-home.txt').write_text(text);print(text,flush=True)
 assert 'COMPACT HOME VISIBILITY CHECKS' in text and 'FAILED' not in text,text
 adb(['shell','am','start','-W','-n','app.awaken.rpg/.LauncherActivity','--es','page','home']);time.sleep(2)
 adb(['exec-out','screencap','-p'],output=log/'screens/compact-home.png')
finally:
 adb(['shell','settings','put','system','font_scale','1.0']);adb(['shell','wm','size','reset']);adb(['shell','wm','density','reset'])
print('COMPACT HOME CHECKS PASSED',flush=True)
