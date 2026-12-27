package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.widget.TextView;
/** Display formatting only; stored titles and progression formulas remain intact. */
public final class SystemIdentity {
 private static Bitmap portrait;
 public static synchronized Bitmap portrait(Context c){if(portrait==null){BitmapFactory.Options o=new BitmapFactory.Options();o.inScaled=false;o.inSampleSize=2;portrait=BitmapFactory.decodeResource(c.getResources(),R.drawable.hunter_portrait,o);}return portrait;}
 public static TextView code(Context c,String text,int color){TextView v=SystemUi.label(c,text,11,color,true);v.setTypeface(AnimeStyle.enabled(c)?AnimeStyle.display(c):Typeface.create("monospace",0));v.setLetterSpacing(.1f);return v;}
 public static String path(Store db){DailyPlan.Config p=DailyPlan.get(db);String goal=p==null?"BALANCED":p.profile.optString("goal","BALANCED");return goal.equals("STRENGTH")?"POWER":goal.equals("MENTAL")?"FOCUS":goal.equals("AGILITY")?"AGILITY":goal.equals("VITALITY")?"VITALITY":"BALANCE";}
 public static String title(Store db,Store.Quest q){String s=q.title;if(DailyPlan.managed(db,q.id)&&s.endsWith(" · plan"))return s.substring(0,s.length()-7);return s;}
 public static String objective(Context c,Store.Quest q){if(q.exercise!=null)return q.exercise.summary(q.target);TrainerRules r=TrainerRules.get(c,q);return r.configured?(r.reps>0?r.reps+" REPS  /  ":"")+r.seconds+" TRACKED SEC":"CHOOSE A CAMERA OBJECTIVE";}
}
