package app.awaken.rpg;
import android.service.wallpaper.*;import android.view.*;import android.graphics.*;
/** A quiet quotation wallpaper rendered locally at the actual display resolution. */
public class ShadowWallpaperService extends WallpaperService {
 public Engine onCreateEngine(){QuoteBackdrop.load(this);return new QuoteEngine();}
 class QuoteEngine extends Engine {
  boolean visible;final Paint paint=new Paint(3);
  public void onVisibilityChanged(boolean value){visible=value;if(value)draw();}
  public void onSurfaceChanged(SurfaceHolder holder,int format,int width,int height){super.onSurfaceChanged(holder,format,width,height);draw();}
  public void onSurfaceRedrawNeeded(SurfaceHolder holder){draw();}
  public void onSurfaceDestroyed(SurfaceHolder holder){visible=false;super.onSurfaceDestroyed(holder);}
  void draw(){if(!visible)return;Canvas c=null;try{c=getSurfaceHolder().lockCanvas();if(c!=null)QuoteBackdrop.draw(c,c.getWidth(),c.getHeight(),paint);}catch(Exception ignored){}finally{if(c!=null)getSurfaceHolder().unlockCanvasAndPost(c);}}
 }
}
