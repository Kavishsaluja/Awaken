package app.awaken.rpg;

import android.content.Context;
import android.graphics.*;
import android.os.SystemClock;
import android.view.*;
import android.widget.*;
import java.util.*;

/** A real, two-axis app constellation. Native children retain touch and accessibility actions. */
public final class OrbDrawerView extends ViewGroup {
 public interface Listener {void focus(AppCatalog.Entry app);void menu(AppCatalog.Entry app,View tile);}
 private final ArrayList<View> tiles=new ArrayList<>();
 private final ArrayList<TextView> labels=new ArrayList<>();
 private final ArrayList<float[]> points=new ArrayList<>();
 private final ArrayList<Integer> order=new ArrayList<>();
 private final HashMap<View,Float> depths=new HashMap<>();
 private final SovereignSealView core;
 private final Paint paint=new Paint(3);
 private final Path path=new Path();
 private final float[] rotated=new float[3];private float cs=1,sn,cp=1,sp;private Shader haloShader,floorShader;
 private static final float[] circleX=new float[91],circleY=new float[91];static{for(int i=0;i<=90;i++){circleX[i]=(float)Math.cos(i*Math.PI/45);circleY[i]=(float)Math.sin(i*Math.PI/45);}}
 private final Listener listener;
 private float yaw=.28f,pitch=-.16f,vx,vy,lastX,lastY,downX,downY,coreSize;
 private boolean dragging,active=true;
 private long last=0;
 private final int slop;
 private VelocityTracker velocity;private final ScaleGestureDetector pinch;private float zoom=1;
 public OrbDrawerView(Context c,List<AppCatalog.Entry> entries,Listener l){
  super(c);listener=l;pinch=new ScaleGestureDetector(c,new ScaleGestureDetector.SimpleOnScaleGestureListener(){public boolean onScale(ScaleGestureDetector d){zoom=Math.max(.7f,Math.min(2f,zoom*d.getScaleFactor()));project();invalidate();return true;}});setClipChildren(false);setClipToPadding(false);setWillNotDraw(false);setChildrenDrawingOrderEnabled(true);
  setContentDescription("Constellation app drawer. Drag in any direction to rotate. Tap an app to focus. Grid view is also available.");
  slop=ViewConfiguration.get(c).getScaledTouchSlop();core=new SovereignSealView(c);core.setAutoAnimate(false);core.setClickable(true);addView(core);
  int n=entries.size();
  for(int i=0;i<n;i++){
   AppCatalog.Entry app=entries.get(i);LinearLayout tile=SystemUi.column(c);tile.setGravity(Gravity.CENTER);
   FrameLayout plate=new FrameLayout(c);plate.setBackground(new GlassSurface(c,177,true,SystemUi.dp(c,16)));
   ImageView icon=new ImageView(c);icon.setImageDrawable(app.icon==null?null:app.icon.getConstantState()!=null?app.icon.getConstantState().newDrawable(c.getResources()).mutate():app.icon);icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
   plate.addView(icon,new FrameLayout.LayoutParams(SystemUi.dp(c,35),SystemUi.dp(c,35),Gravity.CENTER));tile.addView(plate,new LinearLayout.LayoutParams(SystemUi.dp(c,51),SystemUi.dp(c,51)));
   TextView label=SystemUi.label(c,app.label,11,0xffffffff,false);label.setTypeface(Typeface.create("sans-serif",0));label.setSingleLine(true);label.setEllipsize(android.text.TextUtils.TruncateAt.END);label.setGravity(Gravity.CENTER);label.setShadowLayer(3,0,1,Color.BLACK);
   LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,SystemUi.dp(c,21));lp.topMargin=SystemUi.dp(c,3);tile.addView(label,lp);labels.add(label);
   tile.setContentDescription("Focus "+app.label);tile.setFocusable(true);tile.setOnClickListener(v->{SystemUi.feedback(v);SystemAudio.play(c,R.raw.ui_open);listener.focus(app);});tile.setOnLongClickListener(v->{listener.menu(app,tile);return true;});addView(tile);tiles.add(tile);
   // Fibonacci sampling covers a sphere without a privileged equator or repeating flat ring.
   double y=1-2*(i+.5)/Math.max(1,n),radius=Math.sqrt(Math.max(0,1-y*y)),angle=i*Math.PI*(3-Math.sqrt(5));
   points.add(new float[]{(float)(Math.cos(angle)*radius),(float)y,(float)(Math.sin(angle)*radius)});
  }
 }
 private final Runnable animateFrame=new Runnable(){public void run(){
  if(!active||!isShown()||getWindowVisibility()!=VISIBLE){last=0;return;}
  long now=SystemClock.uptimeMillis();float dt=last==0?0:Math.min(.05f,(now-last)/1000f);last=now;boolean motion=SystemUi.motion(getContext());
  if(motion&&!dragging){yaw+=dt*(.075f+vx);pitch=clamp(pitch+dt*vy,-1.25f,1.25f);vx*=Math.pow(.055,dt);vy*=Math.pow(.055,dt);}
  project();core.setTime(motion?now/1000f:0);invalidate();if(motion)postDelayed(this,33);
 }};
 private float clamp(float value,float min,float max){return Math.max(min,Math.min(max,value));}
 public void setActive(boolean value){active=value;core.setActive(value);last=0;removeCallbacks(animateFrame);if(!value){vx=vy=0;releaseVelocity();}else{invalidate();post(animateFrame);}}
 public void setSystemState(SovereignSealView.State state,float progress){core.setState(state,progress);}
 private float radius(){return Math.min(getWidth()*.405f,getHeight()*.37f);}
 @Override protected void onMeasure(int ws,int hs){
  int w=MeasureSpec.getSize(ws),h=MeasureSpec.getSize(hs);setMeasuredDimension(w,h);coreSize=Math.min(w*.405f,h*.37f)*1.44f;
  core.measure(MeasureSpec.makeMeasureSpec((int)coreSize,MeasureSpec.EXACTLY),MeasureSpec.makeMeasureSpec((int)coreSize,MeasureSpec.EXACTLY));
  for(View tile:tiles)tile.measure(MeasureSpec.makeMeasureSpec(SystemUi.dp(getContext(),76),MeasureSpec.EXACTLY),MeasureSpec.makeMeasureSpec(SystemUi.dp(getContext(),78),MeasureSpec.EXACTLY));
 }
 @Override protected void onLayout(boolean changed,int l,int t,int r,int b){
  float cx=getWidth()/2f,cy=getHeight()*.45f;core.layout((int)(cx-coreSize/2),(int)(cy-coreSize/2),(int)(cx+coreSize/2),(int)(cy+coreSize/2));
  for(View tile:tiles)tile.layout((int)(cx-tile.getMeasuredWidth()/2),(int)(cy-tile.getMeasuredHeight()/2),(int)(cx+tile.getMeasuredWidth()/2),(int)(cy+tile.getMeasuredHeight()/2));project();
 }
 private float[] rotate(float px,float py,float pz){
  float x=px*cs+pz*sn,z=-px*sn+pz*cs,y=py*cp-z*sp;z=py*sp+z*cp;
  rotated[0]=x;rotated[1]=y;rotated[2]=z;return rotated;
 }
 @Override protected void onSizeChanged(int w,int h,int oldw,int oldh){super.onSizeChanged(w,h,oldw,oldh);float r=radius();if(r>0){haloShader=new RadialGradient(w/2f,h*.45f,r*1.3f,new int[]{0x30000000,0x24000000,0x00000000},null,Shader.TileMode.CLAMP);floorShader=new RadialGradient(w/2f,h*.87f,r*1.08f,new int[]{0x55ffffff,0x14000000,0x00000000},null,Shader.TileMode.CLAMP);}}
 private void project(){
  float radius=radius()*zoom;core.setScaleX(zoom);core.setScaleY(zoom);cs=(float)Math.cos(yaw);sn=(float)Math.sin(yaw);cp=(float)Math.cos(pitch);sp=(float)Math.sin(pitch);depths.put(core,0f);
  for(int i=0;i<tiles.size();i++){
   float[] point=points.get(i);float[] p=rotate(point[0],point[1],point[2]);float z=p[2],perspective=1/(1-z*.2f),scale=.88f+z*.16f;View v=tiles.get(i);
   v.setTranslationX(p[0]*radius*perspective);v.setTranslationY(p[1]*radius*perspective);v.setScaleX(scale);v.setScaleY(scale);
   v.setAlpha(.64f+(z+1)*.18f);v.setRotationY(-p[0]*16);v.setRotationX(p[1]*10);labels.get(i).setAlpha(z<-.1f?.22f:1);depths.put(v,z);
  }
  order.clear();for(int i=0;i<getChildCount();i++)order.add(i);Collections.sort(order,(a,b)->Float.compare(depths.get(getChildAt(a)),depths.get(getChildAt(b))));
 }
 @Override protected int getChildDrawingOrder(int count,int position){return order.size()==count?order.get(position):position;}
 @Override protected void onDraw(Canvas canvas){
  super.onDraw(canvas);float cx=getWidth()/2f,cy=getHeight()*.45f,r=radius()*zoom;if(r<1)return;
  paint.setStyle(Paint.Style.FILL);paint.setShader(haloShader);canvas.drawCircle(cx,cy,r*1.3f,paint);paint.setShader(null);
  // Subtle great circles rotate in the same coordinate system as the installed app tiles.
  paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(Math.max(1,getResources().getDisplayMetrics().density*.6f));
  for(int ring=0;ring<3;ring++){
   path.reset();for(int step=0;step<=90;step++){
    float x=circleX[step],y=circleY[step];float[] p=rotate(ring==2?0:x,ring==1?0:ring==2?x:y,ring==0?0:y);float k=1/(1-p[2]*.2f),px=cx+p[0]*r*k,py=cy+p[1]*r*k;
    if(step==0)path.moveTo(px,py);else path.lineTo(px,py);
   }paint.setColor(ring==0?0x46ffffff:0x24ffffff);canvas.drawPath(path,paint);
  }
  float floor=getHeight()*.87f,wide=r*1.08f;paint.setStyle(Paint.Style.FILL);paint.setShader(floorShader);canvas.drawOval(cx-wide,floor-wide*.18f,cx+wide,floor+wide*.18f,paint);paint.setShader(null);
  paint.setStyle(Paint.Style.STROKE);paint.setColor(0x70ffffff);canvas.drawOval(cx-wide,floor-wide*.14f,cx+wide,floor+wide*.14f,paint);paint.setColor(0x50ffffff);canvas.drawOval(cx-wide*.78f,floor-wide*.08f,cx+wide*.78f,floor+wide*.08f,paint);paint.setStyle(Paint.Style.FILL);
 }
 private void rotateTo(float x,float y){float dx=x-lastX,dy=y-lastY;yaw+=dx*.008f;pitch=clamp(pitch+dy*.007f,-1.25f,1.25f);lastX=x;lastY=y;project();invalidate();}
 private void begin(MotionEvent e){downX=lastX=e.getX();downY=lastY=e.getY();dragging=false;vx=vy=0;releaseVelocity();velocity=VelocityTracker.obtain();velocity.addMovement(e);}
 private void releaseVelocity(){if(velocity!=null){velocity.recycle();velocity=null;}}
 @Override public boolean dispatchTouchEvent(MotionEvent e){pinch.onTouchEvent(e);return super.dispatchTouchEvent(e);}
 @Override public boolean onInterceptTouchEvent(MotionEvent e){
  if(e.getPointerCount()>1){getParent().requestDisallowInterceptTouchEvent(true);return true;}switch(e.getActionMasked()){
   case MotionEvent.ACTION_DOWN:begin(e);return false;
   case MotionEvent.ACTION_MOVE:if(velocity!=null)velocity.addMovement(e);if(Math.hypot(e.getX()-downX,e.getY()-downY)>slop){dragging=true;rotateTo(e.getX(),e.getY());getParent().requestDisallowInterceptTouchEvent(true);return true;}break;
   case MotionEvent.ACTION_UP:case MotionEvent.ACTION_CANCEL:dragging=false;releaseVelocity();break;
  }return false;
 }
 @Override public boolean onTouchEvent(MotionEvent e){
  if(e.getPointerCount()>1||pinch.isInProgress()){dragging=true;lastX=e.getX();lastY=e.getY();return true;}switch(e.getActionMasked()){
   case MotionEvent.ACTION_DOWN:begin(e);return true;
   case MotionEvent.ACTION_MOVE:
    if(velocity!=null)velocity.addMovement(e);dragging=true;rotateTo(e.getX(),e.getY());return true;
   case MotionEvent.ACTION_UP:
    if(velocity!=null&&SystemUi.motion(getContext())){velocity.addMovement(e);velocity.computeCurrentVelocity(1000);vx=clamp(velocity.getXVelocity()*.003f,-2,2);vy=clamp(velocity.getYVelocity()*.002f,-1,1);}
    releaseVelocity();dragging=false;getParent().requestDisallowInterceptTouchEvent(false);invalidate();return true;
   case MotionEvent.ACTION_CANCEL:releaseVelocity();dragging=false;vx=vy=0;getParent().requestDisallowInterceptTouchEvent(false);invalidate();return true;
  }return true;
 }
 @Override protected void onAttachedToWindow(){super.onAttachedToWindow();removeCallbacks(animateFrame);if(active)post(animateFrame);}
 @Override protected void onDetachedFromWindow(){removeCallbacks(animateFrame);releaseVelocity();super.onDetachedFromWindow();}
 @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);last=0;removeCallbacks(animateFrame);if(visibility==VISIBLE&&active)post(animateFrame);}
}
