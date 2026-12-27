package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.os.SystemClock;import android.view.View;
/** Finite manga slash / focus-line burst. Readability and reduced-motion controls remain intact. */
public class SystemVfxView extends View {
 private final Paint p=new Paint(3);private final RectF slashRect=new RectF();private boolean active=true;private long burstAt=-10000;
 public SystemVfxView(Context c){super(c);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);setClickable(false);}
 public void setActive(boolean value){active=value;if(value)invalidate();}
 public boolean running(){long age=SystemClock.uptimeMillis()-burstAt;return active&&SystemUi.motion(getContext())&&getContext().getSharedPreferences("awaken",0).getBoolean("effects",true)&&age>=0&&age<880;}
 public void burst(){if(!getContext().getSharedPreferences("awaken",0).getBoolean("effects",true))return;burstAt=SystemClock.uptimeMillis();invalidate();}
 public static void drawEffects(Canvas c,int w,int h,float t,Paint p){}
 protected void onDraw(Canvas c){if(!running()||!isShown()||getWindowVisibility()!=VISIBLE)return;float age=(SystemClock.uptimeMillis()-burstAt)/880f,w=getWidth(),h=getHeight(),cx=w*.5f,cy=h*.34f;boolean anime=AnimeStyle.enabled(getContext());p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(SystemUi.dp(getContext(),1));p.setColor(((int)(110*(1-age))<<24)|0xffffff);c.drawCircle(cx,cy,w*(.08f+age*.58f),p);
  if(anime){p.setColor(((int)(75*(1-age))<<24)|0xffffff);for(int i=0;i<22;i++){double a=i*Math.PI*2/22+.13;float outer=w*(.7f+age*.2f),inner=outer*(.57f+(i%3)*.08f);c.drawLine(cx+(float)Math.cos(a)*inner,cy+(float)Math.sin(a)*inner,cx+(float)Math.cos(a)*outer,cy+(float)Math.sin(a)*outer,p);}Bitmap slash=AnimeStyle.slash(getContext());if(slash!=null&&age<.7f){float reveal=Math.min(1,age/.28f);c.save();c.rotate(-13,cx,cy);c.clipRect(cx-w*.50f,cy-w*.22f,cx-w*.50f+w*reveal,cy+w*.22f);p.setStyle(Paint.Style.FILL);p.setColor(Color.WHITE);p.setAlpha((int)(170*(1-age/.7f)));slashRect.set(cx-w*.47f,cy-w*.16f,cx+w*.47f,cy+w*.16f);c.drawBitmap(slash,null,slashRect,p);p.setAlpha(255);c.restore();}}
  p.setStyle(Paint.Style.FILL);for(int i=0;i<16;i++){double a=i*Math.PI/8;float r=w*(.08f+age*.58f);p.setColor(((int)(150*(1-age))<<24)|0xffffff);c.drawCircle(cx+(float)Math.cos(a)*r,cy+(float)Math.sin(a)*r,SystemUi.dp(getContext(),i%3==0?2:1),p);}p.setAlpha(255);postInvalidateOnAnimation();}
}
