package app.awaken.tests;
import android.app.*;import android.os.*;import java.util.*;import app.awaken.rpg.*;
/** Deterministic public app fixtures for native screenshots; no simulated UI widgets. */
public final class CaptureSetup extends Instrumentation {
 public void onCreate(Bundle b){super.onCreate(b);start();}
 public void onStart(){Set<String> pins=new HashSet<>();for(AppCatalog.Entry e:AppCatalog.load(getTargetContext()))if(Arrays.asList("Phone","Messaging","Calculator","Calendar").contains(e.label))pins.add(e.component.flattenToString());getTargetContext().getSharedPreferences("awaken",0).edit().putString("name","Hunter").putBoolean("launcher_intro",true).putBoolean("dock_initialized",true).putStringSet("dock",pins).putBoolean("motion",false).putBoolean("system_sound",false).putBoolean("orb_drawer",true).putBoolean("split_clock",false).commit();Bundle out=new Bundle();out.putString("stream","Prepared "+pins.size()+" real installed app pins for native captures");finish(Activity.RESULT_OK,out);}
}
