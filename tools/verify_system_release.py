"""Verify a locally built System APK; optional baseline establishes byte-level continuity."""
import argparse,hashlib,json,pathlib,struct,subprocess,zipfile
p=argparse.ArgumentParser();p.add_argument('--apk',default='out/Awaken.apk');p.add_argument('--baseline-apk');p.add_argument('--baseline-source');p.add_argument('--sdk',default='/tmp/android-sdk');a=p.parse_args()
root=pathlib.Path(__file__).resolve().parents[1];apk=root/a.apk;out=root/'validation/motion91';out.mkdir(parents=True,exist_ok=True);bt=pathlib.Path(a.sdk)/'build-tools/35.0.0'
with zipfile.ZipFile(apk) as z:
 assert z.testzip() is None
 names=z.namelist();models=[n for n in names if n.endswith(('.task','.tflite'))];demos=[n for n in names if n.startswith('res/raw/demo_') and n.endswith('.mp4')]
 assert len(models)==4 and len(demos)==12
 assert all(z.getinfo(n).compress_type==zipfile.ZIP_STORED for n in models+demos)
 abis=sorted({n.split('/')[1] for n in names if n.startswith('lib/') and n.endswith('.so')});assert abis==['arm64-v8a','armeabi-v7a','x86','x86_64']
 cues=[n for n in names if n.startswith('res/raw/system_') and n.endswith('.ogg')];assert len(cues)==4
 assert any(n.endswith('/hunter_portrait.png') for n in names)
 changed=[];preserved=None
 if a.baseline_apk:
  with zipfile.ZipFile(a.baseline_apk) as old:
   selected=[n for n in old.namelist() if n.startswith(('assets/models/','lib/','res/raw/coach_','res/raw/ui_','res/raw/demo_'))]
   changed=[n for n in selected if n not in names or old.read(n)!=z.read(n)];assert all(n.startswith('res/raw/demo_') for n in changed),changed;preserved=len(selected)-len(changed)
 alignment={}
 for n in names:
  if n.startswith('lib/arm64-v8a/') and n.endswith('.so'):
   b=z.read(n);assert b[:4]==b'\x7fELF' and b[4]==2
   off=struct.unpack_from('<Q',b,32)[0];size,count=struct.unpack_from('<HH',b,54)
   values=[struct.unpack_from('<Q',b,off+i*size+48)[0] for i in range(count) if struct.unpack_from('<I',b,off+i*size)[0]==1];assert values and min(values)>=16384;alignment[n]=values
 (out/'native-alignment.json').write_text(json.dumps(alignment,indent=2)+'\n')
 sha=hashlib.sha256(apk.read_bytes()).hexdigest();x={'versionName':'9.1.0','versionCode':15,'apkBytes':apk.stat().st_size,'apkSha256':sha,'unchangedBundledRuntimeModelAudioGuideMembers':preserved,'changedMembers':changed,'bundledModels':4,'bundledGuides':12,'modelsAndGuidesUncompressed':True,'nativeAbis':abis,'modelHashes':{n:hashlib.sha256(z.read(n)).hexdigest() for n in models},'newOriginalCues':cues,'signingCertificateSha256':'5815db4f835041e6970333bf991005d77ef422756fb776479ed5a706e1d4d93a'}
for cmd,file in [(['apksigner','verify','--verbose','--min-sdk-version','23','--print-certs'],'signature.txt'),(['aapt','dump','badging'],'manifest.txt'),(['aapt','dump','permissions'],'permissions.txt')]:
 value=subprocess.check_output([str(bt/cmd[0]),*cmd[1:],str(apk)],text=True);(out/file).write_text(value)
 if file=='signature.txt':assert x['signingCertificateSha256'] in value and 'v1 scheme (JAR signing): true' in value and 'v2 scheme (APK Signature Scheme v2): true' in value
 if file=='permissions.txt':
  for perm in ['INTERNET','ACCESS_NETWORK_STATE','RECORD_AUDIO']:assert 'android.permission.'+perm not in value
subprocess.run([str(bt/'zipalign'),'-c','-P','16','4',str(apk)],check=True)
newer=[str(n.relative_to(root)) for n in (root/'app/src/main').rglob('*') if n.is_file() and n.stat().st_mtime>apk.stat().st_mtime];assert not newer,('Rebuild after editing production files',newer)
if a.baseline_source:
 with zipfile.ZipFile(a.baseline_source) as base:
  engine={n:(root/'app/src/main/java/app/awaken/rpg'/(n+'.java')).read_bytes()==base.read('Awaken/app/src/main/java/app/awaken/rpg/'+n+'.java') for n in ['Store','DailyPlan','Rules','TrainerRules','LocalVision','LocalMotion','CoachPolicy','OfflineRuntime']};assert all(engine.values());(out/'engine-source-comparison.json').write_text(json.dumps(engine,indent=2)+'\n')
(out/'packaging.json').write_text(json.dumps(x,indent=2)+'\n');(out/'APK-SHA256.txt').write_text(sha+'  Awaken.apk\n');print('VERIFIED:',sha,apk.stat().st_size,'bytes;',preserved,'baseline members unchanged')
