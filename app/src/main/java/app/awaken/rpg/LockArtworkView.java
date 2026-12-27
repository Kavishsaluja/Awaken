package app.awaken.rpg;

import android.content.Context;
import android.graphics.*;
import android.os.SystemClock;
import android.view.View;

/** Original hunter art with a finite orbital seal reveal. Also renders the system lock wallpaper. */
public final class LockArtworkView extends View {
 private final Paint ink=new Paint(3);private final Path path=new Path();private final RectF dst=new RectF();
 private boolean active;private long born;private int insetTop;
 public LockArtworkView(Context c){super(c);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
 public void setActive(boolean on){active=on;born=SystemClock.uptimeMillis();removeCallbacks(frame);invalidate();}
 private final Runnable frame=()->invalidate();
 public boolean animated(){return active&&isShown()&&hasWindowFocus()&&SystemUi.motion(getContext())&&getContext().getSharedPreferences("awaken",0).getBoolean("effects",true)&&SystemClock.uptimeMillis()-born<2400;}
 @Override protected void onDraw(Canvas c){super.onDraw(c);float t=animated()?(SystemClock.uptimeMillis()-born)/2400f:1;draw(c,getWidth(),getHeight(),getContext(),t,ink,path,dst);removeCallbacks(frame);if(animated())postDelayed(frame,33);}
 static void draw(Canvas c,int w,int h,Context context,float reveal,Paint p,Path path,RectF dst){
  c.drawColor(Color.BLACK);float u=w/360f,cx=w*.62f,cy=h*.55f,r=w*.43f;
  p.setStyle(Paint.Style.FILL);p.setShader(new RadialGradient(cx,cy,r*1.3f,new int[]{0xff252525,0xff090909,Color.BLACK},null,Shader.TileMode.CLAMP));c.drawCircle(cx,cy,r*1.3f,p);p.setShader(null);
  p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1,u*.65f));
  p.setColor(0xff292929);c.drawLine(w*.08f,h*.14f,w*.08f,h*.86f,p);c.drawLine(w*.92f,h*.14f,w*.92f,h*.86f,p);
  float rotation=reveal>=1?12:12-(1-reveal)*42;
  c.save();c.rotate(rotation,cx,cy);dst.set(cx-r,cy-r,cx+r,cy+r);p.setColor(0xff7b7b7b);c.drawArc(dst,202,122,false,p);c.drawArc(dst,28,100,false,p);dst.inset(u*12,u*12);p.setColor(0xff363636);c.drawOval(dst,p);
  for(int i=0;i<32;i++){float a=(float)(i*Math.PI/16),rr=r+(i%4==0?u*8:u*3);p.setColor(i%4==0?0xffbcbcbc:0xff444444);c.drawLine(cx+(float)Math.cos(a)*r,cy+(float)Math.sin(a)*r,cx+(float)Math.cos(a)*rr,cy+(float)Math.sin(a)*rr,p);}c.restore();
  Bitmap art=AnimeStyle.enabled(context)?AnimeStyle.hunter(context):null;p.setStyle(Paint.Style.FILL);
  if(art!=null){float ah=h*.64f,aw=ah*art.getWidth()/art.getHeight();dst.set(w*.57f-aw*.5f,h*.35f,w*.57f+aw*.5f,h*.35f+ah);p.setColor(Color.WHITE);p.setAlpha(235);p.setColorFilter(Mono.FILTER);c.drawBitmap(art,null,dst,p);p.setColorFilter(null);p.setAlpha(255);}
  else{p.setColor(0xffbcbcbc);path.reset();path.moveTo(w*.29f,h*.77f);path.lineTo(w*.5f,h*.39f);path.lineTo(w*.71f,h*.77f);path.lineTo(w*.62f,h*.77f);path.lineTo(w*.5f,h*.56f);path.lineTo(w*.38f,h*.77f);path.close();c.drawPath(path,p);}
  p.setShader(new LinearGradient(0,h*.7f,0,h,new int[]{0x00000000,0xef000000,Color.BLACK},new float[]{0,.72f,1},Shader.TileMode.CLAMP));c.drawRect(0,h*.7f,w,h,p);p.setShader(null);
  p.setShader(new LinearGradient(0,0,0,h*.4f,new int[]{Color.BLACK,0xec000000,0x00000000},new float[]{0,.56f,1},Shader.TileMode.CLAMP));c.drawRect(0,0,w,h*.4f,p);p.setShader(null);
 }
 static Bitmap wallpaper(Context c,int w,int h){Bitmap b=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);Canvas canvas=new Canvas(b);Paint p=new Paint(3);draw(canvas,w,h,c,1,p,new Path(),new RectF());p.setColor(Color.WHITE);p.setTypeface(AnimeStyle.display(c));p.setTextSize(w*.105f);canvas.drawText("ARISE.",w*.085f,h*.82f,p);p.setTypeface(Typeface.create("sans-serif",0));p.setTextSize(w*.022f);canvas.drawText("A LITTLE STRONGER. EVERY DAY.",w*.09f,h*.845f,p);return b;}
 @Override protected void onDetachedFromWindow(){removeCallbacks(frame);active=false;super.onDetachedFromWindow();}
 @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);removeCallbacks(frame);if(visibility==VISIBLE)invalidate();}
 @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);removeCallbacks(frame);if(focus)invalidate();}
}
