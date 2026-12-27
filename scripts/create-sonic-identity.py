"""Original Awaken audio, synthesized from sine partials and deterministic noise. No samples."""
import math,wave,struct,pathlib,random
root=pathlib.Path(__file__).resolve().parents[1]/'app/src/main/res/raw'
rate=44100
cues={'ui_tap':(.075,[(0,880,.55)]),'ui_open':(.16,[(0,440,.4),(.045,660,.3)]),'ui_complete':(.32,[(0,523.25,.45),(.10,783.99,.3)]),'ui_seal':(.15,[(0,329.63,.4)]),'ui_capture':(.09,[(0,1200,.4)]),'system_entry':(.42,[(0,261.63,.4),(.08,392,.3),(.17,523.25,.22)]),'system_clear':(.55,[(0,523.25,.4),(.12,659.25,.32),(.25,783.99,.27)]),'system_rank':(.78,[(0,392,.35),(.14,523.25,.3),(.29,659.25,.25),(.45,1046.5,.2)])}
for name,(duration,notes) in cues.items():
 samples=[]
 for i in range(int(rate*duration)):
  t=i/rate;v=0
  for start,freq,level in notes:
   dt=t-start
   if dt<0:continue
   attack=min(1,dt/.007);tail=max(0,1-dt/max(.01,duration-start));env=attack*tail*tail*math.exp(-dt*3)
   v+=level*env*(math.sin(2*math.pi*freq*dt)+.12*math.sin(2*math.pi*freq*2*dt))
  v*=min(1,(duration-t)/.014)
  samples.append(max(-.7,min(.7,v))*.64)
 with wave.open(str(root/(name+'.wav')),'wb') as out:out.setparams((1,2,rate,0,'NONE','not compressed'));out.writeframes(b''.join(struct.pack('<h',int(v*32767)) for v in samples))
 # Remove prior encodings of this resource to keep one stable Android ID per name.
 for p in root.glob(name+'.*'):
  if p.suffix!='.wav':p.unlink()
print('Eight original sonic cues generated')
