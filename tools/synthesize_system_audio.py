"""Reproducible original Awaken UI cues; no samples or network input. CC0-1.0."""
import math, pathlib, struct, subprocess, tempfile, wave
root=pathlib.Path(__file__).resolve().parents[1]
for name,duration,notes in [('entry',.78,[392,523.25,783.99]),('clear',1.2,[523.25,659.25,783.99]),('rank',1.8,[392,523.25,659.25,1046.5])]:
 rate=44100; samples=[]
 for i in range(int(rate*duration)):
  t=i/rate;value=0
  for n,hz in enumerate(notes):
   age=t-n*.09
   if age>=0:
    env=min(1,age/.012)*math.exp(-age*3.8)*(min(1,(duration-t)/.12))
    value+=env*(math.sin(2*math.pi*hz*age)+.15*math.sin(2*math.pi*hz*2*age))*.15
  samples.append(struct.pack('<h',int(max(-.95,min(.95,value))*32767)))
 with tempfile.TemporaryDirectory() as tmp:
  wav=pathlib.Path(tmp)/'cue.wav'
  with wave.open(str(wav),'wb') as w:w.setnchannels(1);w.setsampwidth(2);w.setframerate(rate);w.writeframes(b''.join(samples))
  subprocess.run(['ffmpeg','-loglevel','error','-y','-i',str(wav),'-c:a','libvorbis','-q:a','4',str(root/'app/src/main/res/raw'/('system_'+name+'.ogg'))],check=True)
print('Three original cues generated')
