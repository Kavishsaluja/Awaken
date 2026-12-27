package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.view.View;
/** Decorative manga identity portrait. The player's name and actual rank remain separate text. */
public final class AnimePortraitView extends View {
 private final Paint paint=new Paint(3);private final Path mask=new Path();private final Bitmap image;
 public AnimePortraitView(Context c){super(c);image=AnimeStyle.hunter(c);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
 protected void onDraw(Canvas canvas){float w=getWidth(),h=getHeight();if(image==null)return;mask.reset();mask.addRoundRect(new RectF(0,0,w,h),SystemUi.dp(getContext(),8),SystemUi.dp(getContext(),8),Path.Direction.CW);canvas.save();canvas.clipPath(mask);paint.setColor(Color.BLACK);canvas.drawRect(0,0,w,h,paint);Rect src=new Rect((int)(image.getWidth()*.17f),0,(int)(image.getWidth()*.80f),(int)(image.getHeight()*.42f));paint.setColorFilter(Mono.FILTER);canvas.drawBitmap(image,src,new RectF(0,0,w,h),paint);paint.setColorFilter(null);canvas.restore();paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(1);paint.setColor(0xff555555);canvas.drawRoundRect(new RectF(.5f,.5f,w-.5f,h-.5f),SystemUi.dp(getContext(),8),SystemUi.dp(getContext(),8),paint);paint.setStyle(Paint.Style.FILL);}
}
