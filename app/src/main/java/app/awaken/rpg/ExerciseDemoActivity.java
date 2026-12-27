package app.awaken.rpg;
import android.app.*;import android.content.*;import android.os.*;import android.widget.*;
/** Standalone preview for choosing plan exercises. No permission request or camera session. */
public final class ExerciseDemoActivity extends Activity {
 ExerciseDemoView demo;
 public static void open(Context a,String kind){Intent i=new Intent(a,ExerciseDemoActivity.class).putExtra("kind",kind);if(!(a instanceof Activity))i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);a.startActivity(i);}
 public void onCreate(Bundle state){super.onCreate(state);String kind=getIntent().getStringExtra("kind");LocalTask task=LocalTask.get(kind);if(task==null){finish();return;}LinearLayout root=SystemUi.column(this);int p=SystemUi.dp(this,18);root.setPadding(p,p,p,p);if(Build.VERSION.SDK_INT>=35)root.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets z=i.getInsets(android.view.WindowInsets.Type.systemBars()|android.view.WindowInsets.Type.displayCutout());v.setPadding(p+z.left,p+z.top,p+z.right,p+z.bottom);return i;});root.addView(SystemUi.label(this,task.name,25,SystemUi.INK,true));SystemUi.gap(root,10);demo=new ExerciseDemoView(this);demo.show(kind);root.addView(demo,new LinearLayout.LayoutParams(-1,0,1));SystemUi.gap(root,12);root.addView(SystemUi.label(this,ExerciseDemoView.setup(kind),12,SystemUi.CYAN,true));SystemUi.gap(root,8);root.addView(SystemUi.label(this,ExerciseDemoView.cue(kind),15,SystemUi.MUTED,false));SystemUi.gap(root,14);root.addView(SystemUi.button(this,"BACK",true,this::finish));setContentView(SystemUi.background(this,root,.96f));}
 protected void onResume(){super.onResume();if(demo!=null)demo.setActive(true);}protected void onPause(){if(demo!=null)demo.setActive(false);super.onPause();}
}
