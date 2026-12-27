package app.awaken.rpg;
import android.content.*;import android.provider.Settings;import android.view.accessibility.*;import android.accessibilityservice.*;import java.util.*;
public final class QuestGuard {
 public static SharedPreferences prefs(Context c){return c.getSharedPreferences("system_guard",0);}
 public static long questId(Context c,String pkg){return prefs(c).getLong("quest:"+pkg,-1);}
 public static void bind(Context c,String pkg,long id){if(AppCatalog.protectedPackages(c).contains(pkg))return;prefs(c).edit().putLong("quest:"+pkg,id).commit();}
 public static void unbind(Context c,String pkg){prefs(c).edit().remove("quest:"+pkg).commit();}
 public static List<String> bound(Context c){List<String> out=new ArrayList<>();for(String k:prefs(c).getAll().keySet())if(k.startsWith("quest:"))out.add(k.substring(6));Collections.sort(out);return out;}
 public static Store.Quest pending(Context c,Store db,String pkg){SharedPreferences p=prefs(c);long id=questId(c,pkg);if(id<=0||!p.getBoolean("enabled",false))return null;boolean essential=AppCatalog.protectedPackages(c).contains(pkg);for(Store.Quest q:db.quests(true))if(q.id==id&&TrainerRules.gate(c,q,pkg,essential))return q;return null;}
 public static boolean connected(Context c){AccessibilityManager m=c.getSystemService(AccessibilityManager.class);ComponentName wanted=new ComponentName(c,QuestGuardService.class);for(AccessibilityServiceInfo s:m.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)){if(s.getResolveInfo()!=null&&s.getResolveInfo().serviceInfo!=null){android.content.pm.ServiceInfo info=s.getResolveInfo().serviceInfo;if(wanted.equals(new ComponentName(info.packageName,info.name)))return true;}}return false;}
 public static void emergencyRelease(Context c){prefs(c).edit().putLong("release_until",System.currentTimeMillis()+15*60*1000L).commit();}
 public static void openAccessibility(Context c){Intent i=new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);if(!(c instanceof android.app.Activity))i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(i);}
}
