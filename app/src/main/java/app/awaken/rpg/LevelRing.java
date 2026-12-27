package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.view.View;
public final class LevelRing extends View {
 final Paint p=new Paint(3);final int[] level;
 public LevelRing(Context c,int[] level){super(c);this.level=level;setContentDescription("Level "+level[0]+", "+level[1]+" of "+level[2]+" XP");}
 protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),s=Math.min(w,h),x=w/2,y=h/2,r=s*.42f;p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(s*.064f);p.setColor(0xff000000);c.drawCircle(x,y,r,p);p.setShader(new SweepGradient(x,y,new int[]{0xffffffff,0xffffffff,0xffffffff,0xffffffff,0xffffffff},null));c.save();c.rotate(-90,x,y);c.drawArc(x-r,y-r,x+r,y+r,0,360*Math.max(.035f,Math.min(1,level[1]/(float)level[2])),false,p);c.restore();p.setShader(null);p.setStrokeWidth(1);p.setColor(0xffffffff);c.drawCircle(x,y,s*.49f,p);p.setColor(0xff000000);c.drawCircle(x,y,s*.35f,p);p.setStyle(Paint.Style.FILL);p.setColor(SystemUi.INK);p.setTypeface(Typeface.create("sans-serif-medium",0));p.setTextSize(s*.23f);p.setTextAlign(Paint.Align.CENTER);c.drawText("Lv. "+level[0],x,y+s*.08f,p);}
}
