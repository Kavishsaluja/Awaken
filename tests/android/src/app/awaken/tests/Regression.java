package app.awaken.tests;
import android.app.*;import android.os.*;import android.content.*;import app.awaken.rpg.*;import org.json.*;import java.util.*;
public class Regression extends Instrumentation {
 int count=0;
 void check(boolean b,String name){if(!b)throw new AssertionError(name);count++;Bundle step=new Bundle();step.putString("stream","PASS "+name+"\n");sendStatus(0,step);}
 @Override public void onCreate(Bundle args){super.onCreate(args);start();}
 @Override public void onStart(){Context c=getTargetContext();Store s=null;Bundle result=new Bundle();try{
  c.deleteDatabase("awaken.db");s=new Store(c);check(s.quests(true).size()==4,"fresh daily quests");check(s.total()==0,"zero initial XP");
  Store.Quest q=s.quests(true).get(0);check(s.advance(q),"first completion award");check(s.total()==q.xp,"exact quest XP");check(!s.advance(q),"undo no reward");check(s.total()==0,"undo reverses XP");check(s.advance(q),"recompletion");check(s.total()==q.xp,"no farming XP");
  Store.Quest water=s.quests(true).get(2);s.saveQuest(water.id,water.title,water.stat,water.xp,6,water.schedule);water=s.quests(true).get(2);for(int i=0;i<5;i++)check(!s.advance(water),"partial target no XP "+i);check(s.advance(water),"target reached");check(s.total()==q.xp+water.xp,"target reward once");
  int old=s.total();s.journal(3,"A good start");s.journal(4,"Updated reflection");check(s.total()==old+10,"journal daily idempotency");check(s.count("journal")==1,"journal replaced once");
  check(s.awardTimer("timer:test","Focus",25),"timer first award");check(!s.awardTimer("timer:test","Focus",25),"timer duplicate ignored");
  JSONArray logs=new JSONArray();logs.put(new JSONObject().put("exercise","Chair squat").put("reps",8).put("weight",0));int xp=s.finishWorkout("session1","Home",1,10,logs);check(xp==35,"workout actual sets XP");check(s.finishWorkout("session1","Home",1,10,logs)==0,"duplicate finish ignored");check(s.count("sessions")==1,"workout inserted once");
  int total=s.total();s.close();s=new Store(c);check(s.total()==total,"XP survives database reopen");check(s.count("sessions")==1,"workout survives reopen");
  JSONObject backup=s.backup();s.saveQuest(-1,"New quest",3,60,2,"Daily");check(s.quests(false).size()==5,"new quest persisted");s.restore(backup);check(s.quests(false).size()==4,"backup restores quest collection");check(s.total()==total,"backup restores all XP");
  JSONObject broken=new JSONObject(backup.toString());broken.getJSONArray("quests").getJSONObject(0).put("target",0);boolean rejected=false;try{s.restore(broken);}catch(Exception ex){rejected=true;}check(rejected,"invalid backup rejected");check(s.total()==total&&s.quests(false).size()==4,"invalid backup leaves data untouched");
  broken=new JSONObject(backup.toString());broken.getJSONArray("sessions").getJSONObject(0).put("logs","[42]");rejected=false;try{s.restore(broken);}catch(Exception ex){rejected=true;}check(rejected,"invalid nested workout data rejected");
  s.saveQuest(q.id,"Edited quest",1,20,3,"Daily");check(s.total()==total-q.xp,"editing resets only current quest award");check(s.quests(true).get(0).value==0,"edited quest progress reset");s.archive(q.id);check(s.quests(false).size()==3,"archiving hides active quest");
  
  QuestGuard.prefs(c).edit().clear().commit();Store.Quest pending=s.quests(true).get(0);if(pending.value>=pending.target)s.advance(pending);
  QuestGuard.bind(c,"app.awaken.leisure",pending.id);check(QuestGuard.pending(c,s,"app.awaken.leisure")==null,"guard initially off");
  QuestGuard.prefs(c).edit().putBoolean("enabled",true).commit();check(QuestGuard.pending(c,s,"app.awaken.leisure")!=null,"incomplete linked quest gated");
  while(true){Store.Quest task=s.quests(true).get(0);if(task.value>=task.target)break;s.advance(task);}check(QuestGuard.pending(c,s,"app.awaken.leisure")==null,"completion releases linked app");
  QuestGuard.bind(c,"com.android.settings",pending.id);check(QuestGuard.questId(c,"com.android.settings")==-1,"cannot gate Android settings");
  JSONObject launcher=LauncherBackup.export(c);LauncherBackup.validate(launcher);LauncherBackup.apply(c,launcher);check(!QuestGuard.prefs(c).getBoolean("enabled",true),"restore never silently enables penalties");
  QuestGuard.prefs(c).edit().putBoolean("enabled",true).commit();QuestGuard.emergencyRelease(c);check(QuestGuard.prefs(c).getLong("release_until",0)>System.currentTimeMillis(),"emergency release deadline persisted");
  android.content.Intent home=new android.content.Intent(android.content.Intent.ACTION_MAIN).addCategory(android.content.Intent.CATEGORY_HOME);boolean homeFound=false;for(android.content.pm.ResolveInfo r:c.getPackageManager().queryIntentActivities(home,0))if(r.activityInfo!=null&&r.activityInfo.name.equals("app.awaken.rpg.LauncherActivity"))homeFound=true;check(homeFound,"selectable Android HOME activity registered");
  QuestGuard.prefs(c).edit().clear().commit();
  s.close();s=null;c.deleteDatabase("awaken.db");result.putString("stream","ALL "+count+" ANDROID DATABASE REGRESSIONS PASSED\n");finish(Activity.RESULT_OK,result);
 }catch(Throwable e){if(s!=null)s.close();result.putString("stream","FAILED after "+count+": "+android.util.Log.getStackTraceString(e));finish(Activity.RESULT_CANCELED,result);}}
}
