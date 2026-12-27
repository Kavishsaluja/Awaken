package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.view.View;
/** Small consistent vector icons; never raster screenshots of controls. */
public final class NeonIcon extends View {
 final Paint p=new Paint(3);final String kind;final int tint;final boolean badge;
 public NeonIcon(Context c,String kind,int tint,boolean badge){super(c);this.kind=kind;this.tint=tint;this.badge=badge;setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
 void line(Canvas c,float...xy){Path q=new Path();q.moveTo(xy[0],xy[1]);for(int i=2;i<xy.length;i+=2)q.lineTo(xy[i],xy[i+1]);c.drawPath(q,p);}
 protected void onDraw(Canvas original){super.onDraw(original);Canvas c=original;float size=Math.min(getWidth(),getHeight());c.save();c.translate((getWidth()-size)/2,(getHeight()-size)/2);c.scale(size/48,size/48);if(badge){p.setStyle(Paint.Style.FILL);p.setShader(new RadialGradient(18,10,42,new int[]{0xffffffff,0xff000000},null,Shader.TileMode.CLAMP));c.drawCircle(24,24,23,p);p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(.8f);p.setColor(0xffffffff);c.drawCircle(24,24,23,p);c.translate(7,7);c.scale(34f/48,34f/48);}p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);p.setStrokeWidth(2.1f);p.setColor(tint);
 switch(kind){
 case "home":line(c,7,22,24,8,41,22);line(c,12,20,12,40,21,40,21,29,28,29,28,40,36,40,36,20);break;
 case "apps":for(int x=11;x<=29;x+=18)for(int y=11;y<=29;y+=18)c.drawRoundRect(x,y,x+10,y+10,2,2,p);break;
 case "quest":case "strength":line(c,7,20,7,28);line(c,12,15,12,33);line(c,17,18,17,30);line(c,17,24,31,24);line(c,31,18,31,30);line(c,36,15,36,33);line(c,41,20,41,28);break;
 case "book":line(c,24,39,24,12);line(c,24,13,17,9,6,10,6,35,16,34,24,39,32,34,42,35,42,10,32,9,24,13);break;
 case "water":Path drop=new Path();drop.moveTo(24,6);drop.cubicTo(20,14,10,23,10,30);drop.cubicTo(10,46,38,46,38,30);drop.cubicTo(38,23,28,14,24,6);p.setShader(new LinearGradient(12,6,38,42,0xffffffff,0xffffffff,Shader.TileMode.CLAMP));c.drawPath(drop,p);p.setShader(null);line(c,17,30,18,34,22,36);break;
 case "camera":c.drawRoundRect(7,14,41,38,5,5,p);line(c,16,14,19,9,29,9,32,14);c.drawCircle(24,26,8,p);break;
 case "profile":c.drawCircle(24,15,7,p);c.drawArc(10,25,38,47,185,170,false,p);break;
 case "shield":line(c,24,7,39,13,37,30,32,37,24,42,16,37,11,30,9,13,24,7);line(c,17,24,22,29,31,19);break;
 case "motion":c.drawArc(7,7,41,41,-80,285,false,p);c.drawArc(14,14,34,34,30,270,false,p);line(c,30,7,36,7,37,14);break;
 case "sound":line(c,8,20,15,20,24,12,24,37,15,29,8,29,8,20);c.drawArc(20,15,36,34,-65,130,false,p);c.drawArc(17,7,43,42,-65,130,false,p);break;
 case "star":Path star=new Path();for(int i=0;i<10;i++){double a=-Math.PI/2+i*Math.PI/5;float r=i%2==0?19:9;float x=24+(float)Math.cos(a)*r,y=24+(float)Math.sin(a)*r;if(i==0)star.moveTo(x,y);else star.lineTo(x,y);}star.close();c.drawPath(star,p);break;
 case "history":c.drawCircle(24,24,17,p);line(c,24,13,24,24,32,29);break;
 case "journal":c.drawRoundRect(12,7,36,42,3,3,p);line(c,18,7,18,42);for(int i=16;i<=32;i+=8)line(c,23,i,30,i);break;
 case "backup":c.drawOval(9,7,39,20,p);c.drawArc(9,16,39,32,0,180,false,p);c.drawArc(9,28,39,42,0,180,false,p);line(c,9,13,9,35);line(c,39,13,39,35);break;
 case "wallpaper":c.drawRoundRect(8,8,40,40,3,3,p);c.drawCircle(30,17,3,p);line(c,9,33,20,21,28,29,33,25,40,34);break;
 case "access":c.drawCircle(24,9,4,p);line(c,9,18,24,22,39,18);line(c,24,22,24,30,15,42);line(c,24,30,33,42);break;
 case "warning":line(c,24,7,43,40,5,40,24,7);line(c,24,18,24,28);c.drawPoint(24,34,p);break;
 case "guide":c.drawCircle(24,24,17,p);c.drawArc(18.5f,13,29.5f,23,185,210,false,p);line(c,28.5f,20.9f,24,25,24,28.5f);c.drawPoint(24,34,p);break;
 case "settings":for(int i=0;i<8;i++){c.save();c.rotate(i*45,24,24);line(c,22,6,26,6,27,12,21,12,22,6);c.restore();}c.drawCircle(24,24,14,p);c.drawCircle(24,24,6,p);break;
 case "arrow":line(c,11,24,37,24);line(c,26,13,37,24,26,35);break;
 case "back":line(c,37,24,11,24);line(c,22,13,11,24,22,35);break;
 case "close":line(c,13,13,35,35);line(c,35,13,13,35);break;
 case "search":c.drawCircle(20,20,11,p);line(c,28,28,39,39);break;
 case "heart":Path heart=new Path();heart.moveTo(24,40);heart.cubicTo(0,25,5,6,17,10);heart.lineTo(24,17);heart.lineTo(31,10);heart.cubicTo(43,6,48,25,24,40);c.drawPath(heart,p);break;
 case "gem":p.setShader(new LinearGradient(6,4,42,44,0xffffffff,0xffffffff,Shader.TileMode.CLAMP));line(c,24,2,31,18,45,24,31,30,24,46,17,30,3,24,17,18,24,2);line(c,24,2,24,46);line(c,3,24,45,24);line(c,17,18,31,30);line(c,31,18,17,30);p.setShader(null);break;
 default:c.drawCircle(24,24,17,p);line(c,24,13,24,35);line(c,13,24,35,24);
 }c.restore();}
}
