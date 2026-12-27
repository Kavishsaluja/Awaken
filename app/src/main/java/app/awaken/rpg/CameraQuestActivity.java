package app.awaken.rpg;
import android.app.*;import android.content.*;import android.os.*;import android.util.Size;
/** Routes supported goals to local camera tracking and catalogue goals to explicit self logging. */
public final class CameraQuestActivity extends Activity {
 public static void open(Activity a,Store.Quest q){a.startActivityForResult(new Intent(a,q.exercise!=null&&!q.exercise.camera()?ExerciseSessionActivity.class:AiTrainerActivity.class).putExtra("quest",q.id),800);}
 public void onCreate(Bundle b){super.onCreate(b);startActivity(new Intent(this,AiTrainerActivity.class).putExtra("quest",getIntent().getLongExtra("quest",-1)));finish();}
 static Size choose(Size[] sizes,int edge){if(sizes==null||sizes.length==0)throw new IllegalArgumentException("No supported camera size");Size pick=null;for(Size z:sizes)if(Math.max(z.getWidth(),z.getHeight())<=edge&&(pick==null||(long)z.getWidth()*z.getHeight()>(long)pick.getWidth()*pick.getHeight()))pick=z;if(pick==null){pick=sizes[0];for(Size z:sizes)if((long)z.getWidth()*z.getHeight()<(long)pick.getWidth()*pick.getHeight())pick=z;}return pick;}
}
