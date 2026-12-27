package app.awaken.rpg;

import android.content.Context;
import android.graphics.*;
import android.os.SystemClock;
import android.view.*;
import android.widget.*;

/** Visual-only motion: the native cells, labels and launch targets never move. */
public final class KineticGridView extends GridView {
 private final Paint ink=new Paint(Paint.ANTI_ALIAS_FLAG);
 private final RectF ring=new RectF();
 private String effect="orbit";
 private boolean active=true,attached;
 private long impulse=-1;private final long phaseOrigin=SystemClock.uptimeMillis();
 private float downX,downY,leanX,leanY;
 static final long DURATION=1600;
 private final Runnable next=()->{if(animated())invalidate();else resetPlates();};
 public KineticGridView(Context c){super(c);setClipChildren(false);setWillNotDraw(false);setOnScrollListener(new OnScrollListener(){
  int first=-1,top=Integer.MIN_VALUE;
  public void onScrollStateChanged(AbsListView v,int state){if(state!=SCROLL_STATE_IDLE)kick();}
  public void onScroll(AbsListView v,int start,int visible,int total){int y=getChildCount()==0?0:getChildAt(0).getTop();if(first!=start||top!=y){first=start;top=y;kick();}}
 });}
 static String normalize(String s){return "wobble".equals(s)||"still".equals(s)?s:"orbit";}
 public String effect(){return effect;}
 public void setEffect(String value){effect=normalize(value);resetPlates();kick();}
 public void setActive(boolean value){active=value;removeCallbacks(next);if(value)kick();else resetPlates();}
 public boolean animated(){return active&&attached&&isShown()&&!"still".equals(effect)&&SystemUi.motion(getContext())&&impulse>=0&&SystemClock.uptimeMillis()-impulse<DURATION;}
 public void kick(){if(!active)return;impulse=SystemClock.uptimeMillis();removeCallbacks(next);invalidate();}
 private View plate(View child){return child.findViewWithTag("drawer_plate");}
 private void resetPlates(){for(int i=0;i<getChildCount();i++){View p=plate(getChildAt(i));if(p!=null){p.setTranslationX(0);p.setTranslationY(0);p.setRotation(0);p.setRotationX(0);p.setRotationY(0);p.setScaleX(1);p.setScaleY(1);}}}
 @Override protected void dispatchDraw(Canvas c){
  boolean moving=animated();float age=impulse<0?DURATION:SystemClock.uptimeMillis()-impulse;
  float strength=moving?(float)Math.pow(Math.max(0,1-age/DURATION),1.45):0;
  float time=age/1000f,u=getResources().getDisplayMetrics().density;
  if("orbit".equals(effect)&&SystemUi.motion(getContext())&&getContext().getSharedPreferences("awaken",0).getBoolean("effects",true)){
   ink.setStyle(Paint.Style.STROKE);ink.setStrokeWidth(Math.max(1,u*.6f));ink.setColor(0x18ffffff);
   c.save();c.rotate(-24,getWidth()*.5f,getHeight()*.48f);
   ring.set(getWidth()*.06f,getHeight()*.28f,getWidth()*.94f,getHeight()*.68f);c.drawOval(ring,ink);
   ring.inset(-u*16,u*20);c.drawOval(ring,ink);c.restore();
  }
  for(int i=0;i<getChildCount();i++){
   View p=plate(getChildAt(i));if(p==null)continue;float phase=(SystemClock.uptimeMillis()-phaseOrigin)/1000f*6+(getFirstVisiblePosition()+i)*2.39996f;
   if(moving&&"orbit".equals(effect)){
    p.setTranslationX((float)Math.cos(phase)*u*7*strength);p.setTranslationY((float)Math.sin(phase)*u*7*strength);
    p.setRotationY((float)Math.sin(phase)*9*strength);p.setRotation((float)Math.cos(phase)*2*strength);
   }else if(moving){
    float spring=(float)Math.sin(time*13+i*.55f)*strength;
    p.setRotation((spring*4+leanX*3)*strength);p.setRotationY(leanX*8*strength);p.setRotationX(-leanY*8*strength);
    p.setTranslationY(-Math.abs(spring)*u*4);
   }else{p.setTranslationX(0);p.setTranslationY(0);p.setRotation(0);p.setRotationX(0);p.setRotationY(0);}
  }
  super.dispatchDraw(c);
  removeCallbacks(next);if(moving)postDelayed(next,33);
 }
 @Override public boolean dispatchTouchEvent(MotionEvent e){
  if(e.getActionMasked()==MotionEvent.ACTION_DOWN){downX=e.getX();downY=e.getY();leanX=leanY=0;kick();}
  else if(e.getActionMasked()==MotionEvent.ACTION_MOVE){leanX=Math.max(-1,Math.min(1,(e.getX()-downX)/Math.max(1,getWidth()*.3f)));leanY=Math.max(-1,Math.min(1,(e.getY()-downY)/Math.max(1,getHeight()*.3f)));kick();}
  else if(e.getActionMasked()==MotionEvent.ACTION_UP||e.getActionMasked()==MotionEvent.ACTION_CANCEL)kick();
  return super.dispatchTouchEvent(e);
 }
 @Override protected void onAttachedToWindow(){super.onAttachedToWindow();attached=true;kick();}
 @Override protected void onDetachedFromWindow(){attached=false;removeCallbacks(next);resetPlates();super.onDetachedFromWindow();}
 @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);removeCallbacks(next);if(visibility==VISIBLE)kick();else resetPlates();}
}
