package app.awaken.rpg;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.time.*;
import java.time.format.*;
import java.util.Locale;

/** A visual layer over Android Keyguard. Android alone accepts device credentials. */
public final class LockSceneActivity extends Activity {
 LockArtworkView artwork;SwipeUnlockView unlock;TextView clock,date,state,progress;
 private final Handler handler=new Handler();private boolean resumed,pendingUnlock;private String day="";private boolean stacked;
 private final Runnable tick=new Runnable(){public void run(){if(!resumed)return;updateClock();handler.postDelayed(this,1000*(60-LocalTime.now().getSecond()));}};
 int d(float n){return SystemUi.dp(this,n);}
 TextView text(String s,int size){return TrainingUi.text(this,s,size,false);}
 @Override public void onCreate(Bundle saved){super.onCreate(saved);if(Build.VERSION.SDK_INT>=27)setShowWhenLocked(true);else getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
  getWindow().setStatusBarColor(Color.TRANSPARENT);getWindow().setNavigationBarColor(Color.BLACK);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE|View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);if(Build.VERSION.SDK_INT>=29)getWindow().setNavigationBarContrastEnforced(false);
  FrameLayout root=new FrameLayout(this);artwork=new LockArtworkView(this);root.addView(artwork,new FrameLayout.LayoutParams(-1,-1));LinearLayout column=SystemUi.column(this);column.setPadding(d(28),d(36),d(28),d(18));column.setOnApplyWindowInsetsListener((v,in)->{int left=in.getSystemWindowInsetLeft(),right=in.getSystemWindowInsetRight(),top=in.getSystemWindowInsetTop(),bottom=in.getSystemWindowInsetBottom();if(Build.VERSION.SDK_INT>=28&&in.getDisplayCutout()!=null){left=Math.max(left,in.getDisplayCutout().getSafeInsetLeft());right=Math.max(right,in.getDisplayCutout().getSafeInsetRight());top=Math.max(top,in.getDisplayCutout().getSafeInsetTop());}v.setPadding(d(28)+left,d(14)+top,d(28)+right,d(16)+bottom);return in;});root.addView(column,new FrameLayout.LayoutParams(-1,-1));setContentView(root);column.requestApplyInsets();
  LinearLayout header=SystemUi.row(this);TextView title=TrainingUi.meta(this,"A W A K E N");header.addView(title,new LinearLayout.LayoutParams(0,-2,1));TextView close=text("×",28);close.setGravity(Gravity.CENTER);close.setContentDescription("Show Android lock screen");close.setOnClickListener(v->finish());header.addView(close,new LinearLayout.LayoutParams(d(48),d(48)));column.addView(header);
  FrameLayout middle=new FrameLayout(this);column.addView(middle,new LinearLayout.LayoutParams(-1,0,1));LinearLayout time=SystemUi.column(this);time.setPadding(0,d(14),0,0);date=TrainingUi.meta(this,"");date.setTextColor(0xffdddddd);time.addView(date);SystemUi.gap(time,10);stacked=getResources().getConfiguration().screenHeightDp>=500;clock=text("",stacked?112:72);clock.setTypeface(AnimeStyle.display(this));clock.setIncludeFontPadding(false);clock.setLineSpacing(-d(19),1);clock.setLetterSpacing(-.035f);clock.setAutoSizeTextTypeUniformWithConfiguration(52,112,2,android.util.TypedValue.COMPLEX_UNIT_SP);clock.setContentDescription("Current time");time.addView(clock,new LinearLayout.LayoutParams(-1,d(!stacked?76:getResources().getConfiguration().screenHeightDp<650?155:220)));middle.addView(time,new FrameLayout.LayoutParams(-1,-2,Gravity.TOP));
  LinearLayout words=SystemUi.column(this);TextView arise=text("ARISE.",32);arise.setTypeface(AnimeStyle.display(this));words.addView(arise);TextView motto=TrainingUi.meta(this,"A LITTLE STRONGER.\nEVERY DAY.");motto.setLineSpacing(d(4),1);words.addView(motto);FrameLayout.LayoutParams wp=new FrameLayout.LayoutParams(-1,-2,Gravity.BOTTOM);wp.bottomMargin=d(16);middle.addView(words,wp);middle.addOnLayoutChangeListener((v,l,t,r,b,ol,ot,or,ob)->words.setVisibility(b-t<time.getMeasuredHeight()+words.getMeasuredHeight()+d(16)?View.INVISIBLE:View.VISIBLE));
  progress=text("",12);progress.setTextColor(0xffc7c7c7);progress.setPadding(0,d(8),0,d(12));column.addView(progress);state=TrainingUi.meta(this,"");state.setTextSize(10);state.setGravity(Gravity.CENTER);state.setMinHeight(d(30));column.addView(state);unlock=new SwipeUnlockView(this,this::requestUnlock);column.addView(unlock,new LinearLayout.LayoutParams(-1,d(64)));TextView hint=text("Android protects your unlock.",11);hint.setTextColor(0xff919191);hint.setGravity(Gravity.CENTER);hint.setPadding(0,d(10),0,0);column.addView(hint);
 }
 private KeyguardManager keyguard(){return (KeyguardManager)getSystemService(KEYGUARD_SERVICE);}
 void updateClock(){LocalTime now=LocalTime.now();boolean twentyFour=android.text.format.DateFormat.is24HourFormat(this);clock.setText(now.format(DateTimeFormatter.ofPattern((twentyFour?"HH":"h")+(stacked?"\nmm":":mm"),Locale.getDefault())));clock.setContentDescription(now.format(DateTimeFormatter.ofPattern(twentyFour?"HH:mm":"h:mm a",Locale.getDefault())));date.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("EEE, d MMMM",Locale.getDefault()))+(twentyFour?"":"  /  "+now.format(DateTimeFormatter.ofPattern("a",Locale.getDefault()))));if(!pendingUnlock)state.setText(keyguard().isKeyguardLocked()?"ANDROID LOCK IS ACTIVE":"LOCK SCENE / PREVIEW");String today=LocalDate.now().toString();if(!today.equals(day)){day=today;updateProgress();}}
 private void updateProgress(){boolean show=getSharedPreferences("awaken",0).getBoolean("lock_show_progress",false);progress.setVisibility(show?View.VISIBLE:View.GONE);if(show){try(Store db=new Store(this)){int done=0,total=0;for(Store.Quest q:db.quests(true)){total++;if(q.value>=q.target)done++;}progress.setText("TODAY’S ORDERS   "+done+" / "+total);}catch(Exception e){progress.setVisibility(View.GONE);}}}
 void requestUnlock(){if(pendingUnlock||isFinishing())return;KeyguardManager k=keyguard();if(!k.isKeyguardLocked()){enterHome();return;}pendingUnlock=true;unlock.setReady(false);state.setText("CONTINUE WITH ANDROID UNLOCK");try{k.requestDismissKeyguard(this,new KeyguardManager.KeyguardDismissCallback(){
   @Override public void onDismissSucceeded(){if(!isFinishing()&&!isDestroyed()){pendingUnlock=false;enterHome();}}
   @Override public void onDismissCancelled(){restoreUnlock("Unlock cancelled. Try again when ready.");}
   @Override public void onDismissError(){restoreUnlock("Use × to open Android’s lock screen.");}
  });}catch(RuntimeException e){restoreUnlock("Use × to open Android’s lock screen.");}}
 private void restoreUnlock(String message){if(isFinishing()||isDestroyed())return;pendingUnlock=false;unlock.setReady(true);state.setText(message);state.announceForAccessibility(message);}
 private void enterHome(){if(keyguard().isKeyguardLocked()){restoreUnlock("Finish Android unlock to continue.");return;}SystemAudio.play(this,R.raw.ui_open);startActivity(new Intent(this,LauncherActivity.class).putExtra("page","home").addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP));finish();}
 @Override protected void onResume(){super.onResume();resumed=true;day="";handler.removeCallbacks(tick);handler.post(tick);artwork.setActive(true);if(!pendingUnlock)unlock.setReady(true);}
 @Override protected void onPause(){resumed=false;handler.removeCallbacks(tick);artwork.setActive(false);super.onPause();}
 @Override protected void onDestroy(){handler.removeCallbacksAndMessages(null);super.onDestroy();}
}
