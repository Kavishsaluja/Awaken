package app.awaken.rpg;
import android.content.*;import java.security.KeyStore;
/** One-time conversion: retain progress, retire cloud credentials and review new measurement commitments. */
final class OfflineRuntime {
 static void prepare(Context c){SharedPreferences p=c.getSharedPreferences("offline",0);if(p.getInt("migration",0)>=1)return;try{KeyStore key=KeyStore.getInstance("AndroidKeyStore");key.load(null);if(key.containsAlias("Awaken.Gemini.v1"))key.deleteEntry("Awaken.Gemini.v1");}catch(Exception ignored){}c.getSharedPreferences("gemini_secret",0).edit().clear().commit();c.getSharedPreferences("gemini",0).edit().clear().commit();SharedPreferences.Editor e=c.getSharedPreferences("trainer",0).edit();for(String k:new String[]{"live_model","flash_model","mode","focus_quest","focus_day"})e.remove(k);e.commit();TrainerRules.prefs(c).edit().clear().commit();QuestGuard.prefs(c).edit().putBoolean("enabled",false).remove("release_until").commit();p.edit().putInt("migration",1).commit();}
}
