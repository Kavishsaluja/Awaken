package app.awaken.rpg;
import android.content.Context;import android.graphics.*;import android.view.View;
/** Signature is a quiet native field; the previously selected Threshold art remains optional. */
public final class QuoteBackdrop extends View {
 private final Paint p=new Paint(3);private final boolean art,threshold;private static Bitmap wallpaper;
 public static synchronized void load(Context c){if(wallpaper==null){BitmapFactory.Options o=new BitmapFactory.Options();o.inScaled=false;o.inSampleSize=2;wallpaper=BitmapFactory.decodeResource(c.getResources(),R.drawable.monarch_threshold,o);}}
 public QuoteBackdrop(Context c){this(c,true);}public QuoteBackdrop(Context c,boolean image){super(c);art=image;threshold=c.getSharedPreferences("awaken",0).getString("wallpaper_style","signature").equals("threshold");if(image&&threshold)load(c);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
 protected void onDraw(Canvas c){if(art&&threshold)drawThreshold(c,getWidth(),getHeight(),p);else if(art)draw(c,getWidth(),getHeight(),p);else drawField(c,getWidth(),getHeight(),p);}
 public static Bitmap bitmap(int w,int h){Bitmap b=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);draw(new Canvas(b),w,h,new Paint(3));return b;}
 public static void draw(Canvas c,int w,int h,Paint p){c.drawColor(Color.BLACK);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(Math.max(1,w/900f));p.setColor(0x10ffffff);float center=w*.5f;for(int i=0;i<3;i++){float spread=w*(.20f+i*.13f);Path fold=new Path();fold.moveTo(center-spread,h*.76f);fold.lineTo(center,h*(.20f+i*.035f));fold.lineTo(center+spread,h*.76f);c.drawPath(fold,p);}p.setShader(new LinearGradient(0,h*.35f,0,h*.8f,0x00000000,0xff000000,Shader.TileMode.CLAMP));p.setStyle(Paint.Style.FILL);c.drawRect(0,0,w,h,p);p.setShader(null);}
 static void drawThreshold(Canvas c,int w,int h,Paint p){c.drawColor(Color.BLACK);if(wallpaper==null||w<1||h<1)return;float scale=Math.max(w/(float)wallpaper.getWidth(),h/(float)wallpaper.getHeight()),bw=wallpaper.getWidth()*scale,bh=wallpaper.getHeight()*scale;p.setColorFilter(Mono.FILTER);p.setAlpha(110);c.drawBitmap(wallpaper,null,new RectF((w-bw)/2,(h-bh)/2,(w+bw)/2,(h+bh)/2),p);p.setAlpha(255);p.setColorFilter(null);}
 public static void drawField(Canvas c,int w,int h,Paint p){c.drawColor(Color.BLACK);}
}
