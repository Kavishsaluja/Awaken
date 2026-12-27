package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.os.SystemClock;import android.view.View;
/** The Fractured Seal: a native levitating obsidian monolith, never a bitmap sphere. */
public final class SovereignSealView extends View {
 public enum State {IDLE,QUEST_ACTIVE,DAY_CLEAR,GUARDED}
 private State state=State.IDLE;private float progress;private boolean active=true,auto=true;private float external=-1;private final long epoch=SystemClock.uptimeMillis();private final Paint p=new Paint(3);private final Path shape=new Path();
 public SovereignSealView(Context c){super(c);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
 public void setActive(boolean b){active=b;if(b)invalidate();}public void setAutoAnimate(boolean b){auto=b;}public void setTime(float t){external=t;invalidate();}public State state(){return state;}public float progress(){return progress;}public void setState(State s,float q){state=s;progress=Math.max(0,Math.min(1,q));invalidate();}
 protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),r=Math.min(w,h)*.39f;if(r<1)return;boolean move=SystemUi.motion(getContext());float t=move?(external>=0?external:(SystemClock.uptimeMillis()-epoch)/1000f):0,cx=w/2,cy=h/2+(float)Math.sin(t*1.3)*r*.035f;float breathe=move?.78f+.22f*(float)Math.sin(t*.8):1;
  p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1,w*.004f));p.setColor(0x55ffffff);c.drawLine(cx,cy-r*1.18f,cx,cy-r*.92f,p);c.drawLine(cx,cy+r*.92f,cx,cy+r*1.18f,p);
  shape.reset();shape.moveTo(cx,cy-r);shape.lineTo(cx+r*.35f,cy-r*.15f);shape.lineTo(cx+r*.12f,cy+r*.64f);shape.lineTo(cx,cy+r);shape.lineTo(cx-r*.31f,cy+r*.12f);shape.lineTo(cx-r*.14f,cy-r*.72f);shape.close();p.setStyle(Paint.Style.FILL);p.setColor(0xff020202);c.drawPath(shape,p);p.setStyle(Paint.Style.STROKE);p.setColor(Color.WHITE);p.setAlpha((int)(220*breathe));p.setStrokeWidth(Math.max(1,w*.005f));c.drawPath(shape,p);p.setAlpha(255);
  p.setColor(0xffdddddd);p.setStrokeWidth(Math.max(1,w*.003f));c.drawLine(cx,cy-r,cx-r*.04f,cy+r*.4f,p);c.drawLine(cx+r*.35f,cy-r*.15f,cx-r*.31f,cy+r*.12f,p);p.setColor(0x55ffffff);c.drawLine(cx-r*.14f,cy-r*.72f,cx+r*.12f,cy+r*.64f,p);
  for(int side=-1;side<=1;side+=2)for(int i=0;i<3;i++){float drift=move?(float)Math.sin(t*.7+i+side)*r*.025f:0,x=cx+side*r*(.51f+i*.15f),y=cy+r*(i-1)*.33f+drift;shape.reset();shape.moveTo(x,y-r*.19f);shape.lineTo(x+side*r*.095f,y+r*.04f);shape.lineTo(x,y+r*.2f);shape.lineTo(x-side*r*.04f,y);shape.close();p.setStyle(Paint.Style.FILL);p.setColor(0xff000000);c.drawPath(shape,p);p.setStyle(Paint.Style.STROKE);p.setColor(i<Math.round(progress*3)?0xffffffff:0x99ffffff);p.setStrokeWidth(Math.max(1,w*.003f));c.drawPath(shape,p);}
  if(state==State.GUARDED){p.setColor(Color.WHITE);p.setStrokeWidth(Math.max(1,w*.012f));c.drawLine(cx-r*.52f,cy-r*.33f,cx+r*.52f,cy+r*.33f,p);c.drawLine(cx+r*.52f,cy-r*.33f,cx-r*.52f,cy+r*.33f,p);}else if(state==State.DAY_CLEAR){p.setColor(Color.WHITE);p.setStrokeWidth(Math.max(1,w*.009f));c.drawLine(cx-r*.35f,cy+r*1.15f,cx+r*.35f,cy+r*1.15f,p);}p.setStyle(Paint.Style.FILL);p.setAlpha(255);
  if(active&&auto&&move&&isShown()&&getWindowVisibility()==VISIBLE)postInvalidateDelayed(33);
 }
 protected void onVisibilityChanged(View v,int s){super.onVisibilityChanged(v,s);if(s==VISIBLE)invalidate();}protected void onWindowVisibilityChanged(int s){super.onWindowVisibilityChanged(s);if(s==VISIBLE)invalidate();}
}
