package app.awaken.rpg;
import android.graphics.*;import android.widget.ImageView;
/** One shared filter keeps installed app icons and retained artwork achromatic. */
public final class Mono {public static final ColorMatrixColorFilter FILTER;static{ColorMatrix m=new ColorMatrix();m.setSaturation(0);FILTER=new ColorMatrixColorFilter(m);}public static void image(ImageView v){v.setColorFilter(FILTER);}}
