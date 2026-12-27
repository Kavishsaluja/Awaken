package app.awaken.rpg;

import android.content.Context;import android.graphics.*;import android.os.SystemClock;import android.view.View;
/** Original Aperture A. One vector geometry for the app, home, navigation and reward identity. */
public final class AwakenMarkView extends View {
 private final Paint paint=new Paint(3);private final Path left=new Path(),right=new Path(),bridge=new Path();
 private long started;private boolean active;
 public AwakenMarkView(Context c){super(c);left.moveTo(5,42);left.lineTo(23,5);left.lineTo(28,15);left.lineTo(15,42);left.close();right.moveTo(29,19);right.lineTo(41,42);right.lineTo(31,42);right.lineTo(24,28);right.close();bridge.moveTo(16,33);bridge.lineTo(29,33);bridge.lineTo(32,39);bridge.lineTo(13,39);bridge.close();setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
 public void reveal(){active=SystemUi.motion(getContext());started=SystemClock.uptimeMillis();invalidate();}
 protected void onDraw(Canvas canvas){float size=Math.min(getWidth(),getHeight());canvas.save();canvas.translate((getWidth()-size)/2,(getHeight()-size)/2);canvas.scale(size/48,size/48);paint.setStyle(Paint.Style.FILL);paint.setColor(Color.WHITE);canvas.drawPath(left,paint);canvas.drawPath(right,paint);canvas.drawPath(bridge,paint);long age=SystemClock.uptimeMillis()-started;if(active&&age<800){float y=44-age/800f*40;paint.setColor(0xff000000);paint.setAlpha((int)(150*(1-age/800f)));canvas.drawRect(4,y-1,42,y+1,paint);paint.setAlpha(255);postInvalidateOnAnimation();}else active=false;canvas.restore();}
 protected void onDetachedFromWindow(){active=false;super.onDetachedFromWindow();}
}
