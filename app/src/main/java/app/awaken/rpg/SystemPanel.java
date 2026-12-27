package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.graphics.drawable.Drawable;
/** Quiet black native surface. No decorative corners or repeated glints. */
public final class SystemPanel extends Drawable {
 private final Paint paint=new Paint(3);private final float radius;private final int line;private int alpha=255;
 public SystemPanel(Context context,boolean selected){radius=SystemUi.dp(context,12);line=selected?0xffdedede:0xff303030;}
 public void draw(Canvas canvas){Rect b=getBounds();RectF box=new RectF(b.left+.5f,b.top+.5f,b.right-.5f,b.bottom-.5f);paint.setStyle(Paint.Style.FILL);paint.setColor(Color.BLACK);paint.setAlpha(alpha);canvas.drawRoundRect(box,radius,radius,paint);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(1);paint.setColor(line);paint.setAlpha(alpha);canvas.drawRoundRect(box,radius,radius,paint);}
 public void setAlpha(int a){alpha=a;invalidateSelf();}public void setColorFilter(ColorFilter f){paint.setColorFilter(f);invalidateSelf();}public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
