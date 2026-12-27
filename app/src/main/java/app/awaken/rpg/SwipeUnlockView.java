package app.awaken.rpg;

import android.content.Context;
import android.graphics.*;
import android.view.*;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/** Native accessible action; a short or cancelled drag cannot dismiss the scene. */
public final class SwipeUnlockView extends View {
 private final Paint ink=new Paint(3);private final RectF rect=new RectF();private final Runnable unlock;
 private float startX,startY,travel;private boolean tracking,enabled=true;private final int slop;
 public SwipeUnlockView(Context c,Runnable action){super(c);unlock=action;slop=ViewConfiguration.get(c).getScaledTouchSlop();setClickable(true);setFocusable(true);setContentDescription("Unlock with Android. Swipe up or double tap.");setMinimumHeight(SystemUi.dp(c,64));}
 public void setReady(boolean ready){enabled=ready;travel=0;setEnabled(ready);invalidate();}
 @Override protected void onDraw(Canvas c){float u=getResources().getDisplayMetrics().density,w=getWidth(),h=getHeight();rect.set(1,1,w-1,h-1);ink.setStyle(Paint.Style.FILL);ink.setColor(Color.BLACK);c.drawRoundRect(rect,14*u,14*u,ink);ink.setStyle(Paint.Style.STROKE);ink.setStrokeWidth(u);ink.setColor(enabled?0xffeeeeee:0xff555555);c.drawRoundRect(rect,14*u,14*u,ink);float x=27*u,y=h*.5f-travel*u*10;Path a=new Path();a.moveTo(x-5*u,y+3*u);a.lineTo(x,y-2*u);a.lineTo(x+5*u,y+3*u);c.drawPath(a,ink);ink.setStyle(Paint.Style.FILL);ink.setTypeface(Typeface.create("sans-serif-medium",0));ink.setTextSize(14*getResources().getDisplayMetrics().scaledDensity);ink.setTextAlign(Paint.Align.CENTER);c.drawText(enabled?"Swipe up to enter":"Waiting for Android…",w*.53f,h*.5f-(ink.ascent()+ink.descent())*.5f,ink);ink.setTextAlign(Paint.Align.LEFT);}
 @Override public boolean onTouchEvent(MotionEvent e){if(!enabled)return true;switch(e.getActionMasked()){
  case MotionEvent.ACTION_DOWN:tracking=true;startX=e.getX();startY=e.getY();getParent().requestDisallowInterceptTouchEvent(true);return true;
  case MotionEvent.ACTION_POINTER_DOWN:tracking=false;travel=0;invalidate();return true;
  case MotionEvent.ACTION_MOVE:if(tracking){travel=Math.max(0,Math.min(1,(startY-e.getY())/SystemUi.dp(getContext(),80)));invalidate();}return true;
  case MotionEvent.ACTION_UP:boolean act=tracking&&(travel>=.65f||Math.hypot(e.getX()-startX,e.getY()-startY)<slop);tracking=false;travel=0;getParent().requestDisallowInterceptTouchEvent(false);invalidate();if(act)performClick();return true;
  case MotionEvent.ACTION_CANCEL:tracking=false;travel=0;getParent().requestDisallowInterceptTouchEvent(false);invalidate();return true;
 }return true;}
 @Override public boolean performClick(){super.performClick();if(enabled){SystemUi.feedback(this);unlock.run();}return true;}
 @Override public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info){super.onInitializeAccessibilityNodeInfo(info);info.setClassName(Button.class.getName());}
}
