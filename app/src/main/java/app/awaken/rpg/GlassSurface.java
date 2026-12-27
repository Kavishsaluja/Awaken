package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.graphics.drawable.Drawable;
/** Legacy constructor retained for callers; now an ink-black cut-corner surface. */
public final class GlassSurface extends Drawable {
 private final SystemPanel panel;public GlassSurface(Context c,int alpha,boolean bright,float radius){panel=new SystemPanel(c,bright);}protected void onBoundsChange(Rect b){panel.setBounds(b);}public void draw(Canvas c){panel.draw(c);}public void setAlpha(int a){panel.setAlpha(a);}public void setColorFilter(ColorFilter f){panel.setColorFilter(f);}public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
