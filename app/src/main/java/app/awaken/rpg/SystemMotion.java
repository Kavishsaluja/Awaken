package app.awaken.rpg;
import android.app.*;import android.content.*;import android.view.*;import android.view.animation.*;import android.widget.*;
/** Shared motion vocabulary. Interruptible, short and absent when system motion is disabled. */
public final class SystemMotion {
 private SystemMotion(){}
 static final PathInterpolator EASE=new PathInterpolator(.2f,.8f,.2f,1);
 public static void reset(View v){if(v==null)return;v.animate().withEndAction(null).cancel();v.clearAnimation();v.setAlpha(1);v.setTranslationX(0);v.setTranslationY(0);v.setScaleX(1);v.setScaleY(1);}
 public static void enterPage(View v){if(v==null)return;reset(v);if(!SystemUi.motion(v.getContext()))return;v.setAlpha(0);v.setTranslationY(SystemUi.dp(v.getContext(),10));v.animate().alpha(1).translationY(0).setDuration(260).setInterpolator(EASE).start();}
 public static void window(Activity a){a.getWindow().setWindowAnimations(SystemUi.motion(a)?R.style.AwakenActivityMotion:0);}
 public static AlertDialog.Builder dialog(Context c){return new AlertDialog.Builder(c,SystemUi.motion(c)?R.style.BlackAlert:R.style.BlackAlertQuiet);}
 public static void grid(GridView grid){if(grid==null)return;if(!SystemUi.motion(grid.getContext())){AlphaAnimation still=new AlphaAnimation(1,1);still.setDuration(0);grid.setLayoutAnimation(new LayoutAnimationController(still,0));return;}AnimationSet set=new AnimationSet(true);set.addAnimation(new AlphaAnimation(0,1));set.addAnimation(new TranslateAnimation(0,0,SystemUi.dp(grid.getContext(),8),0));set.setDuration(200);set.setInterpolator(EASE);LayoutAnimationController controller=new LayoutAnimationController(set,.035f);grid.setLayoutAnimation(controller);grid.scheduleLayoutAnimation();}
}
