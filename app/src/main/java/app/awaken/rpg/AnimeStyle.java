package app.awaken.rpg;
import android.content.Context;import android.graphics.*;
/** Original character art and opt-out styling; no downloads or additional render service. */
final class AnimeStyle {
 private static Bitmap hunter,slash;private static Typeface display;
 static boolean enabled(Context c){return c.getSharedPreferences("awaken",0).getBoolean("anime_mode",true);}
 static synchronized Bitmap hunter(Context c){if(hunter==null){BitmapFactory.Options o=new BitmapFactory.Options();o.inScaled=false;o.inSampleSize=2;hunter=BitmapFactory.decodeResource(c.getResources(),R.drawable.anime_hunter,o);}return hunter;}
 static synchronized Bitmap slash(Context c){if(slash==null){BitmapFactory.Options o=new BitmapFactory.Options();o.inScaled=false;slash=BitmapFactory.decodeResource(c.getResources(),R.drawable.anime_slash,o);}return slash;}
 static synchronized Typeface display(Context c){if(display==null)try{display=Typeface.createFromAsset(c.getAssets(),"fonts/Rajdhani-Bold.ttf");}catch(Exception e){display=SystemUi.font(c,true);}return display;}
}
