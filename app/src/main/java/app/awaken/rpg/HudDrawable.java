package app.awaken.rpg;
import android.graphics.*;import android.graphics.drawable.Drawable;
/** Original vector HUD frame: restrained bevels, luminous corners and layered glass. */
public final class HudDrawable extends Drawable {
 final Paint p=new Paint(3);final int accent;final float density;
 public HudDrawable(int accent,float density){this.accent=accent;this.density=density;}
 public void draw(Canvas c){Rect b=getBounds();float k=11*density;Path shape=new Path();shape.moveTo(b.left+k,b.top);shape.lineTo(b.right,b.top);shape.lineTo(b.right,b.bottom-k);shape.lineTo(b.right-k,b.bottom);shape.lineTo(b.left,b.bottom);shape.lineTo(b.left,b.top+k);shape.close();p.setStyle(Paint.Style.FILL);p.setShader(new LinearGradient(0,b.top,b.right,b.bottom,new int[]{0xf0000000,0xf0000000},null,Shader.TileMode.CLAMP));c.drawPath(shape,p);p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(density);p.setColor(0x55000000);c.drawPath(shape,p);p.setColor(accent);p.setStrokeWidth(2*density);c.drawLine(b.left+k,b.top+1,b.left+k+42*density,b.top+1,p);c.drawLine(b.right-1,b.bottom-k-32*density,b.right-1,b.bottom-k,p);p.setStyle(Paint.Style.FILL);p.setColor(0x44ffffff);c.drawCircle(b.right-10*density,b.top+10*density,1.5f*density,p);}
 public void setAlpha(int a){}public void setColorFilter(ColorFilter f){}public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
