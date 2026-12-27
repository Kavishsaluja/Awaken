package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.graphics.drawable.Drawable;
/** Ink-panel corners for the mission line, with the same black surface and readable text. */
final class MangaPanel extends Drawable {
 private final Paint paint=new Paint(3);private final Path path=new Path();private final float cut;private final int line;private int alpha=255;
 MangaPanel(Context c,boolean active){cut=SystemUi.dp(c,10);line=active?0xffdddddd:0xff454545;}
 protected void onBoundsChange(Rect b){float l=b.left+.5f,t=b.top+.5f,r=b.right-.5f,bot=b.bottom-.5f;path.reset();path.moveTo(l+cut,t);path.lineTo(r,t);path.lineTo(r,bot-cut);path.lineTo(r-cut,bot);path.lineTo(l,bot);path.lineTo(l,t+cut);path.close();}
 public void draw(Canvas canvas){paint.setStyle(Paint.Style.FILL);paint.setColor(Color.BLACK);paint.setAlpha(alpha);canvas.drawPath(path,paint);paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(1);paint.setColor(line);paint.setAlpha(alpha);canvas.drawPath(path,paint);Rect b=getBounds();paint.setColor(0xffdddddd);canvas.drawLine(b.left+cut+8,b.top+1,b.left+cut+30,b.top+1,paint);paint.setStyle(Paint.Style.FILL);}
 public void setAlpha(int a){alpha=a;invalidateSelf();}public void setColorFilter(ColorFilter f){paint.setColorFilter(f);invalidateSelf();}public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
