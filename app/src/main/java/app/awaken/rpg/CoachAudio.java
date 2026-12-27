package app.awaken.rpg;
import android.content.*;import android.media.*;import android.os.SystemClock;
/** Pre-rendered correction voice + local rep tone. No repeating encouragement loop or TTS download. */
final class CoachAudio implements AutoCloseable {
 final Context c;MediaPlayer player;ToneGenerator tone;long lastTone;CoachAudio(Context context){c=context;}
 void rep(){if(!enabled())return;long now=SystemClock.elapsedRealtime();if(now-lastTone<350)return;lastTone=now;try{if(tone==null)tone=new ToneGenerator(AudioManager.STREAM_MUSIC,55);tone.startTone(ToneGenerator.TONE_PROP_ACK,90);}catch(Exception ignored){}}
 boolean enabled(){return c.getSharedPreferences("trainer",0).getBoolean("voice",false);}
 void play(String cue){if(cue.isEmpty()||!enabled())return;int res=c.getResources().getIdentifier("coach_"+cue,"raw",c.getPackageName());if(res==0)return;stop();try{player=MediaPlayer.create(c,res);if(player!=null){player.setOnCompletionListener(p->{if(player==p)stop();});player.start();}}catch(Exception ignored){stop();}}
 void stop(){if(player!=null){try{player.release();}catch(Exception ignored){}player=null;}}
 public void close(){stop();if(tone!=null){tone.release();tone=null;}}
}
