package app.awaken.rpg;

import android.animation.*;import android.content.*;import android.graphics.*;import android.os.*;import android.view.*;import android.view.animation.LinearInterpolator;import android.widget.*;

/** One foreground-only access-denied ceremony. Its removal reveals the real app drawer. */
public final class DeniedAccessView extends FrameLayout {
 private final Surface field;private final ImageView cross;private final Runnable completion;private final Handler handler=new Handler();
 private static Bitmap emblem;
 private static synchronized Bitmap emblem(Context c){if(emblem==null){BitmapFactory.Options o=new BitmapFactory.Options();o.inScaled=false;o.inSampleSize=2;emblem=BitmapFactory.decodeResource(c.getResources(),R.drawable.denial_cross,o);}return emblem;}
 private ValueAnimator animator;private boolean ended,started;private int soundStream;
 final boolean animated;float progress;final long duration;
 private final Runnable quietEnd=()->finish(true);
 public DeniedAccessView(Context c,String app,String quest,Runnable done){super(c);completion=done;animated=SystemUi.motion(c)&&c.getSharedPreferences("awaken",0).getBoolean("effects",true);duration=animated?DenialTiming.DURATION_MS:DenialTiming.QUIET_DURATION_MS;setTag("denied_access_effect");setClickable(true);setFocusableInTouchMode(true);setContentDescription("Access denied. Complete "+quest+" to unlock "+app+". Returning to apps.");
  field=new Surface(c);addView(field,new FrameLayout.LayoutParams(-1,-1));
  LinearLayout content=SystemUi.column(c);content.setGravity(Gravity.CENTER);int pad=SystemUi.dp(c,30);content.setPadding(pad,pad,pad,pad);
  TextView code=SystemIdentity.code(c,"[ SYSTEM / ACCESS DENIED ]",SystemUi.INK);code.setGravity(Gravity.CENTER);content.addView(code);SystemUi.gap(content,14);
  cross=new ImageView(c);cross.setImageBitmap(emblem(c));cross.setScaleType(ImageView.ScaleType.FIT_CENTER);Mono.image(cross);cross.setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);int mark=SystemUi.dp(c,c.getResources().getConfiguration().screenHeightDp<650?142:190);content.addView(cross,new LinearLayout.LayoutParams(mark,mark));SystemUi.gap(content,14);
  TextView title=SystemUi.label(c,"ACCESS DENIED",27,SystemUi.INK,true);title.setGravity(Gravity.CENTER);title.setLetterSpacing(.10f);content.addView(title);SystemUi.gap(content,9);
  TextView name=SystemUi.label(c,app,19,SystemUi.INK,true);name.setGravity(Gravity.CENTER);name.setMaxLines(2);content.addView(name);SystemUi.gap(content,17);
  TextView order=SystemUi.label(c,"Complete your quest to unlock.\n"+quest,14,SystemUi.MUTED,false);order.setGravity(Gravity.CENTER);order.setMaxLines(4);content.addView(order);SystemUi.gap(content,18);
  TextView returning=SystemIdentity.code(c,"RETURNING TO APPS",SystemUi.INK);returning.setGravity(Gravity.CENTER);content.addView(returning);
  addView(content,new FrameLayout.LayoutParams(-1,-1));setOnClickListener(v->finish(true));setOnApplyWindowInsetsListener((v,in)->{content.setPadding(pad+in.getSystemWindowInsetLeft(),pad+in.getSystemWindowInsetTop(),pad+in.getSystemWindowInsetRight(),pad+in.getSystemWindowInsetBottom());return in;});
 }
 public void start(){if(started||ended)return;started=true;requestFocus();announceForAccessibility(getContentDescription());soundStream=SystemAudio.playTracked(getContext(),R.raw.system_denied,.30f);
  if(!animated){field.redAllowed=false;field.invalidate();handler.postDelayed(quietEnd,duration);return;}
  animator=ValueAnimator.ofFloat(0,1);animator.setDuration(duration);animator.setInterpolator(new LinearInterpolator());animator.addUpdateListener(a->{progress=(Float)a.getAnimatedValue();field.redAllowed=SystemUi.motion(getContext());field.invalidate();float pulse=field.redAllowed?DenialTiming.pulse(progress):0;cross.setScaleX(1+.035f*pulse);cross.setScaleY(1+.035f*pulse);setAlpha(field.redAllowed?DenialTiming.opacity(progress):1);});animator.addListener(new AnimatorListenerAdapter(){public void onAnimationEnd(Animator a){finish(true);}});animator.start();
 }
 public boolean running(){return started&&!ended;}public int activeSoundStream(){return soundStream;}
 public void cancel(){finish(false);}public void skip(){finish(true);}
 private void finish(boolean notify){if(ended)return;ended=true;handler.removeCallbacks(quietEnd);if(animator!=null){animator.removeAllListeners();animator.removeAllUpdateListeners();animator.cancel();animator=null;}SystemAudio.stopTracked(soundStream);soundStream=0;setAlpha(0);if(notify&&completion!=null)completion.run();}
 @Override protected void onDetachedFromWindow(){cancel();super.onDetachedFromWindow();}
 private final class Surface extends View {
  final Paint paint=new Paint(3);boolean redAllowed=animated;
  Surface(Context c){super(c);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
  protected void onDraw(Canvas canvas){float w=getWidth(),h=getHeight(),pulse=redAllowed?DenialTiming.pulse(progress):0;canvas.drawColor(Color.argb(222,0,0,0));if(pulse>0)canvas.drawColor(Color.argb(Math.round(68*pulse),220,8,14));
   paint.setStrokeWidth(SystemUi.dp(getContext(),1));paint.setColor(Color.argb(100,255,255,255));float inset=SystemUi.dp(getContext(),18),edge=SystemUi.dp(getContext(),25);for(int side=0;side<2;side++){float x=side==0?inset:w-inset,sign=side==0?1:-1;canvas.drawLine(x,inset,x+edge*sign,inset,paint);canvas.drawLine(x,inset,x,inset+edge,paint);canvas.drawLine(x,h-inset,x+edge*sign,h-inset,paint);canvas.drawLine(x,h-inset,x,h-inset-edge,paint);}
   if(redAllowed){paint.setColor(Color.argb((int)(30*pulse),255,255,255));float y=h*(.20f+.60f*progress);canvas.drawRect(0,y,w,y+SystemUi.dp(getContext(),1),paint);}
  }
 }
}
