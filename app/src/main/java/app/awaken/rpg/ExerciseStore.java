package app.awaken.rpg;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import org.json.*;
import java.time.LocalDate;
import java.util.*;

/** Exercise metadata lives in the same transaction and backup as its quest. */
final class ExerciseStore {
 static void create(SQLiteDatabase d){
  d.execSQL("CREATE TABLE exercise_goals(quest INTEGER PRIMARY KEY,exercise_id TEXT NOT NULL,name TEXT NOT NULL,kind TEXT NOT NULL,unit TEXT NOT NULL,amount INTEGER NOT NULL,tracking TEXT NOT NULL)");
  d.execSQL("CREATE TABLE exercise_sets(id TEXT PRIMARY KEY,quest INTEGER NOT NULL,day TEXT NOT NULL,step INTEGER NOT NULL,unit TEXT NOT NULL,amount INTEGER NOT NULL,elapsed INTEGER NOT NULL,UNIQUE(quest,day,step))");
 }
 static ExerciseGoal goal(JSONObject o)throws JSONException{return new ExerciseGoal(o.getString("exercise_id"),o.getString("name"),o.getString("kind"),o.getString("unit"),o.getInt("amount"),o.getString("tracking"));}
 static Map<Long,ExerciseGoal> goals(SQLiteDatabase d){Map<Long,ExerciseGoal> result=new HashMap<>();try(Cursor c=d.rawQuery("SELECT quest,exercise_id,name,kind,unit,amount,tracking FROM exercise_goals",null)){while(c.moveToNext())result.put(c.getLong(0),new ExerciseGoal(c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getInt(5),c.getString(6)));}return result;}
 static Store.Quest find(Store store,long id){for(Store.Quest q:store.quests(false))if(q.id==id)return q;return null;}
 static long save(Context context,Store store,long id,ExerciseGoal goal,int sets,String schedule,int xp){
  if(sets<1||sets>20||!Arrays.asList("Daily","Weekdays","Weekends").contains(schedule)||xp<1||xp>1000)throw new IllegalArgumentException("Check your sets, schedule and reward");
  if(id>0&&(TrainerRules.committed(context,id)||DailyPlan.managed(store,id)))throw new IllegalStateException("This order is committed or belongs to your daily plan");
  SQLiteDatabase d=store.getWritableDatabase();d.beginTransaction();long saved=id;
  try{
   Store.Quest previous=id>0?find(store,id):null;if(id>0&&previous==null)throw new IllegalStateException("Quest no longer exists");
   ContentValues q=new ContentValues();q.put("title",goal.name);q.put("stat",0);q.put("xp",xp);q.put("target",sets);q.put("schedule",schedule);
   if(id<1){q.put("created",LocalDate.now().toString());saved=d.insertOrThrow("quests",null,q);}else{
    d.update("quests",q,"id=? AND archived=0",new String[]{""+id});
    boolean changed=previous.exercise==null||!previous.exercise.same(goal)||previous.target!=sets||previous.xp!=xp||!previous.schedule.equals(schedule);
    if(changed){d.delete("checks","quest=? AND day=?",new String[]{""+id,LocalDate.now().toString()});d.delete("events","source=?",new String[]{store.questKey(id)});d.delete("exercise_sets","quest=? AND day=?",new String[]{""+id,LocalDate.now().toString()});}
   }
   ContentValues v=new ContentValues();v.put("quest",saved);v.put("exercise_id",goal.exerciseId);v.put("name",goal.name);v.put("kind",goal.kind);v.put("unit",goal.unit);v.put("amount",goal.amount);v.put("tracking",goal.tracking);d.insertWithOnConflict("exercise_goals",null,v,SQLiteDatabase.CONFLICT_REPLACE);
   d.setTransactionSuccessful();
  }finally{d.endTransaction();}
  if(id>0)TrainerRules.prefs(context).edit().remove("quest:"+id).remove(TrainerRules.lockKey(id)).commit();return saved;
 }
 static boolean record(Store store,Store.Quest original,String day,int reps,long activeMs,String token){
  if(original.exercise==null||original.exercise.camera()||!day.equals(LocalDate.now().toString())||activeMs<0||!token.matches("[a-f0-9-]{36}"))throw new IllegalStateException("This session is no longer valid");
  ExerciseGoal goal=original.exercise;if(goal.timed()?activeMs<goal.amount*1000L:reps<goal.amount)throw new IllegalStateException("Finish this set before saving");
  SQLiteDatabase d=store.getWritableDatabase();d.beginTransaction();try{
   Store.Quest current=find(store,original.id);
   if(current==null||!goal.same(current.exercise)||current.value!=original.value||current.target!=original.target||current.xp!=original.xp||!current.schedule.equals(original.schedule)||current.value>=current.target||!Rules.scheduled(current.schedule,LocalDate.now()))throw new IllegalStateException("Quest changed. Reopen it to start a new set.");
   ContentValues log=new ContentValues();log.put("id",token);log.put("quest",current.id);log.put("day",day);log.put("step",current.value+1);log.put("unit",goal.unit);log.put("amount",goal.amount);log.put("elapsed",activeMs);d.insertOrThrow("exercise_sets",null,log);
   ContentValues progress=new ContentValues();progress.put("quest",current.id);progress.put("day",day);progress.put("value",current.value+1);d.insertWithOnConflict("checks",null,progress,SQLiteDatabase.CONFLICT_REPLACE);
   boolean award=current.value+1>=current.target&&store.eventOnDay(d,store.questKey(current.id),current.xp,current.stat,Math.max(1,current.xp/10),current.title,day);d.setTransactionSuccessful();return award;
  }finally{d.endTransaction();}
 }
 static void validateBackup(JSONObject root,Set<Long> ids)throws JSONException{
  JSONArray goals=root.optJSONArray("exerciseGoals"),sets=root.optJSONArray("exerciseSets");Set<Long> unique=new HashSet<>();
  if(root.has("exerciseGoals")&&goals==null||root.has("exerciseSets")&&sets==null)throw new JSONException("Invalid exercise backup");
  if(goals!=null){if(goals.length()>100000)throw new JSONException("Exercise backup too large");for(int i=0;i<goals.length();i++){JSONObject o=goals.getJSONObject(i);long id=o.getLong("quest");try{goal(o);}catch(IllegalArgumentException e){throw new JSONException(e.getMessage());}if(!ids.contains(id)||!unique.add(id))throw new JSONException("Invalid exercise quest reference");}}
  if(sets!=null){if(sets.length()>100000)throw new JSONException("Exercise history too large");Set<String> tokens=new HashSet<>(),steps=new HashSet<>();for(int i=0;i<sets.length();i++){JSONObject o=sets.getJSONObject(i);String id=o.getString("id"),day=o.getString("day"),unit=o.getString("unit");long quest=o.getLong("quest");int step=o.getInt("step"),amount=o.getInt("amount");try{LocalDate.parse(day);}catch(Exception e){throw new JSONException("Invalid exercise day");}if(!id.matches("[a-f0-9-]{36}")||!tokens.add(id)||!steps.add(quest+":"+day+":"+step)||!ids.contains(quest)||step<1||step>100||(!unit.equals("reps")&&!unit.equals("seconds"))||amount<(unit.equals("seconds")?10:1)||amount>(unit.equals("seconds")?7200:200)||o.getLong("elapsed")<0||o.getLong("elapsed")>86400000)throw new JSONException("Invalid exercise history");}}
 }
 static void restore(SQLiteDatabase d,JSONObject root)throws JSONException{d.delete("exercise_sets",null,null);d.delete("exercise_goals",null,null);String[][] names={{"quest","exercise_id","name","kind","unit","amount","tracking"},{"id","quest","day","step","unit","amount","elapsed"}};for(int i=0;i<2;i++){JSONArray a=root.optJSONArray(i==0?"exerciseGoals":"exerciseSets");if(a==null)continue;for(int j=0;j<a.length();j++){ContentValues v=new ContentValues();JSONObject o=a.getJSONObject(j);for(String col:names[i]){Object value=o.get(col);if(value instanceof Number)v.put(col,((Number)value).longValue());else v.put(col,value.toString());}d.insertOrThrow(i==0?"exercise_goals":"exercise_sets",null,v);}}}
}
