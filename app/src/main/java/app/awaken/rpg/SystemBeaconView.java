package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.os.SystemClock;import android.view.View;
/** A character-led manga panel, with a compact fallback and finite entrance motion. */
public final class SystemBeaconView extends View {
 private final Paint p=new Paint(3);private final int pending,total;private final Path panel=new Path();private final RectF portrait=new RectF();private boolean active;private long epoch;private String path="BALANCE";
 public SystemBeaconView(Context c,int count,int all){super(c);pending=count;total=all;setContentDescription("Arise. "+count+" quests remaining today");}
 public void setPath(String value){path=value;invalidate();}public int pendingOrders(){return pending;}
 public boolean animated(){return active&&SystemUi.motion(getContext())&&SystemClock.uptimeMillis()-epoch<1000&&isShown()&&getWindowVisibility()==VISIBLE;}
 public void setActive(boolean value){active=value;if(value){epoch=SystemClock.uptimeMillis();invalidate();}}
 protected void onDraw(Canvas canvas){float w=getWidth(),h=getHeight();if(w<1||h<1)return;float u=w/340f;boolean anime=AnimeStyle.enabled(getContext()),small=h<128*u;float t=animated()?Math.min(1,(SystemClock.uptimeMillis()-epoch)/650f):1;
  if(!anime||small){p.setStyle(Paint.Style.FILL);p.setTextAlign(Paint.Align.CENTER);p.setTypeface(anime?AnimeStyle.display(getContext()):Typeface.create("serif",0));p.setTextSize((small?28:44)*u);p.setColor(Color.WHITE);canvas.drawText("ARISE.",w/2,h*.48f,p);p.setTypeface(SystemUi.font(getContext(),false));p.setTextSize(10*u);p.setColor(0xffbcbcbc);if(!small)canvas.drawText(pending==0?"ALL QUESTS CLEARED":pending+" QUESTS REMAINING",w/2,h*.48f+28*u,p);return;}
  float top=10*u,bottom=h-10*u,cut=11*u;panel.reset();panel.moveTo(cut,top);panel.lineTo(w-1,top);panel.lineTo(w-1,bottom-cut);panel.lineTo(w-cut,bottom);panel.lineTo(1,bottom);panel.lineTo(1,top+cut);panel.close();canvas.save();canvas.clipPath(panel);p.setColor(Color.BLACK);p.setStyle(Paint.Style.FILL);canvas.drawRect(0,top,w,bottom,p);
  p.setColor(0x24ffffff);for(int row=0;row<8;row++)for(int col=0;col<9;col++){float x=w*.50f+col*12*u,y=top+16*u+row*12*u;canvas.drawCircle(x,y,.65f*u,p);}
  Bitmap image=AnimeStyle.hunter(getContext());if(image!=null){float height=(bottom-top)*1.12f,width=height*image.getWidth()/image.getHeight();float x=w-width+14*u+(1-t)*12*u;portrait.set(x,top-3*u,x+width,top-3*u+height);p.setColor(Color.WHITE);p.setAlpha((int)(210+45*t));p.setColorFilter(Mono.FILTER);canvas.drawBitmap(image,null,portrait,p);p.setColorFilter(null);p.setAlpha(255);}
  p.setShader(new LinearGradient(0,0,w*.65f,0,new int[]{0xff000000,0xf0000000,0x00000000},new float[]{0,.42f,1},Shader.TileMode.CLAMP));canvas.drawRect(0,top,w,bottom,p);p.setShader(null);
  float x=18*u,cy=(top+bottom)*.5f;p.setTextAlign(Paint.Align.LEFT);p.setTypeface(AnimeStyle.display(getContext()));p.setTextSize(10*u);p.setColor(0xffbcbcbc);canvas.drawText("SYSTEM / "+path,x,cy-36*u,p);p.setTextSize(39*u);p.setColor(Color.WHITE);canvas.drawText("ARISE.",x,cy+4*u,p);p.setTypeface(SystemUi.font(getContext(),false));p.setTextSize(11*u);p.setColor(0xffd0d0d0);canvas.drawText(total==0?"Write your first quest":pending==0?"All quests cleared":pending+" daily "+(pending==1?"quest":"quests"),x,cy+25*u,p);p.setColor(0xffdddddd);canvas.drawRect(x,cy+41*u,x+35*u,cy+43*u,p);canvas.restore();p.setStyle(Paint.Style.STROKE);p.setColor(0xff555555);p.setStrokeWidth(1);canvas.drawPath(panel,p);p.setStyle(Paint.Style.FILL);if(animated())postInvalidateOnAnimation();
 }
}
