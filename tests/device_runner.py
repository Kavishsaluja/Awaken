"""File-queue bridge for bounded emulator QA commands in one shared process/network namespace."""
import subprocess as sp,pathlib,os,time,json
root=pathlib.Path(__file__).resolve().parents[1];out=root/os.environ.get('AWAKEN_QA_DIR','build/runner-final');out.mkdir(exist_ok=True)
sdk=pathlib.Path(os.environ.get('ANDROID_SDK_ROOT','/tmp/android-sdk'));adb=str(sdk/'platform-tools/adb');serial='127.0.0.1:5559'
def run(args,timeout=90):return sp.run([adb]+args,stdout=sp.PIPE,stderr=sp.STDOUT,timeout=timeout)
emulog=open(out/'emulator.log','w');emu=sp.Popen([str(sdk/'emulator/emulator'),'-avd',os.environ.get('AWAKEN_QA_AVD','awaken-min'),'-port','5558','-no-window','-no-audio','-no-boot-anim','-accel','off','-gpu','swiftshader_indirect','-memory',os.environ.get('AWAKEN_QA_MEMORY','1024'),'-cores',os.environ.get('AWAKEN_QA_CORES','2'),'-no-snapshot','-no-metrics','-feature','-Vulkan']+(['-read-only'] if os.environ.get('AWAKEN_QA_READ_ONLY')=='1' else []),stdout=emulog,stderr=sp.STDOUT)
try:
 run(['start-server']);end=time.time()+600
 while time.time()<end:
  if emu.poll() is not None:raise RuntimeError('Emulator exited')
  try:
   connection=run(['connect',serial],10)
   (out/'boot-connection.txt').write_text(connection.stdout.decode(errors='replace'))
   result=run(['-s',serial,'shell','getprop sys.boot_completed'],5)
   (out/'boot-status.txt').write_text(result.stdout.decode(errors='replace'))
   if result.stdout.strip()==b'1':break
  except sp.TimeoutExpired:(out/'boot-status.txt').write_text('ADB request timeout')
  time.sleep(3)
 else:raise RuntimeError('Boot timeout')
 (out/'ready').write_text('booted');print('READY',flush=True)
 last=time.time()
 while time.time()-last<1200:
  if (out/'stop').exists():break
  for file in sorted(out.glob('cmd-[0-9][0-9][0-9].json')):
   if file.with_suffix('.result.json').exists():continue
   last=time.time();obj=json.loads(file.read_text())
   try:
    r=run(['-s',serial]+obj['args'],obj.get('timeout',120));result={'code':r.returncode}
    if obj.get('output'):pathlib.Path(obj['output']).write_bytes(r.stdout);result['output']=obj['output']
    else:result['text']=r.stdout.decode(errors='replace')
   except Exception as e:result={'error':str(e)}
   file.with_suffix('.result.json').write_text(json.dumps(result));print(file.name,result if not obj.get('output') else {'saved':obj['output']},flush=True)
  time.sleep(.5)
finally:
 try:run(['-s',serial,'emu','kill'],10)
 except Exception:emu.terminate()
