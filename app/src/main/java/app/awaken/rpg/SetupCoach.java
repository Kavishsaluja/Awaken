package app.awaken.rpg;

import android.app.Activity;
import android.app.role.RoleManager;
import android.content.*;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.provider.Settings;
import android.view.*;
import java.util.*;

/** Centralized mandatory first-time setup state machine and spotlight coachmark controller. */
public final class SetupCoach {
 private static final String TAG_OVERLAY = "setup_coach_overlay";
 private static final String PREF_DONE = "mandatory_setup_done";
 private static final String PREF_GUARD = "setup_guard_done";
 private static final String PREF_LOCK = "setup_lock_done";
 private static final String PREF_AI = "setup_ai_done";
 private static final String PREF_APPS = "setup_apps_done";
 private static final String PREF_TUTORIAL = "tutorial_seen";

 private SetupCoach() {}

 private static SharedPreferences prefs(Context c) {
  return c.getSharedPreferences("awaken", 0);
 }

 public static boolean isPlanDone(Store db) {
  return DailyPlan.get(db) != null;
 }

 public static boolean canChooseHome(Context c) {
  try {
   if (Build.VERSION.SDK_INT >= 29) {
    RoleManager rm = c.getSystemService(RoleManager.class);
    if (rm != null && rm.isRoleAvailable(RoleManager.ROLE_HOME)) return true;
   }
   PackageManager pm = c.getPackageManager();
   return new Intent(Settings.ACTION_HOME_SETTINGS).resolveActivity(pm) != null;
  } catch (Exception e) {
   return false;
  }
 }

 public static boolean isHome(Context c) {
  try {
   if (Build.VERSION.SDK_INT >= 29) {
    RoleManager rm = c.getSystemService(RoleManager.class);
    return rm != null && rm.isRoleHeld(RoleManager.ROLE_HOME);
   }
   ResolveInfo info = c.getPackageManager().resolveActivity(
    new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME),
    PackageManager.MATCH_DEFAULT_ONLY);
   return info != null && info.activityInfo != null
    && info.activityInfo.packageName.equals(c.getPackageName());
  } catch (Exception e) {
   return false;
  }
 }

 public static boolean isHomeDone(Context c) {
  return !canChooseHome(c) || isHome(c);
 }

 public static boolean isGuardDone(Context c, Store db) {
  if (prefs(c).getBoolean(PREF_GUARD, false)) return true;
  if (!QuestGuard.bound(c).isEmpty()) {
   markGuardDone(c);
   return true;
  }
  if (db != null && db.quests(false).isEmpty()) {
   return true;
  }
  return false;
 }

 public static boolean isLockDone(Context c) {
  return prefs(c).getBoolean(PREF_LOCK, false);
 }

 public static boolean isAiDone(Context c) {
  return prefs(c).getBoolean(PREF_AI, false);
 }

 public static boolean isAppsDone(Context c) {
  return prefs(c).getBoolean(PREF_APPS, false);
 }

 public static boolean isTutorialDone(Context c) {
  return prefs(c).getBoolean(PREF_TUTORIAL, false);
 }

 /** Returns 1..7 for the next incomplete mandatory step, or 0 when setup is fully complete. */
 public static int nextStep(Context c, Store db) {
  if (!isPlanDone(db)) return 1;
  if (!isHomeDone(c)) return 2;
  boolean doneBefore = prefs(c).getBoolean(PREF_DONE, false);
  if (!doneBefore) {
   if (!isGuardDone(c, db)) return 3;
   if (!isLockDone(c)) return 4;
  }
  if (!isAiDone(c)) return 5;
  if (!doneBefore) {
   if (!isAppsDone(c)) return 6;
   if (!isTutorialDone(c)) return 7;
   markComplete(c);
  }
  return 0;
 }

 public static boolean needsSetup(Context c, Store db) {
  return nextStep(c, db) != 0;
 }

 public static void markGuardDone(Context c) {
  prefs(c).edit().putBoolean(PREF_GUARD, true).apply();
 }

 public static void markLockDone(Context c) {
  prefs(c).edit().putBoolean(PREF_LOCK, true).apply();
 }

 public static void markAiDone(Context c) {
  prefs(c).edit().putBoolean(PREF_AI, true).apply();
 }

 public static void markAppsDone(Context c) {
  prefs(c).edit().putBoolean(PREF_APPS, true).apply();
 }

 public static void markComplete(Context c) {
  prefs(c).edit()
   .putBoolean(PREF_GUARD, true)
   .putBoolean(PREF_LOCK, true)
   .putBoolean(PREF_APPS, true)
   .putBoolean(PREF_TUTORIAL, true)
   .putBoolean(PREF_DONE, true)
   .apply();
 }

 public static void tag(View v, String coachId) {
  if (v != null) v.setTag("coach:" + coachId);
 }

 public static View findByTag(View root, String coachId) {
  if (root == null) return null;
  String wanted = "coach:" + coachId;
  if (wanted.equals(root.getTag())) return root;
  if (root instanceof ViewGroup) {
   ViewGroup g = (ViewGroup) root;
   for (int i = 0; i < g.getChildCount(); i++) {
    View found = findByTag(g.getChildAt(i), coachId);
    if (found != null) return found;
   }
  }
  return null;
 }

 public static void clear(Activity a) {
  ViewGroup decor = (ViewGroup) a.getWindow().getDecorView();
  View existing = decor.findViewWithTag(TAG_OVERLAY);
  if (existing != null) decor.removeView(existing);
 }

 public static SpotlightOverlayView activeOverlay(Activity a) {
  View found = a.getWindow().getDecorView().findViewWithTag(TAG_OVERLAY);
  return found instanceof SpotlightOverlayView ? (SpotlightOverlayView) found : null;
 }

 public static void pulse(Activity a) {
  SpotlightOverlayView ov = activeOverlay(a);
  if (ov != null) ov.pulseHint();
 }

 public static boolean show(Activity a, String coachId, String stepLabel, String message,
                            String chipText, Runnable onAdvance) {
  clear(a);
  ViewGroup decor = (ViewGroup) a.getWindow().getDecorView();
  View target = findByTag(decor, coachId);
  if (target == null) return false;
  SpotlightOverlayView overlay = new SpotlightOverlayView(a, target, stepLabel, message, chipText, onAdvance);
  overlay.setTag(TAG_OVERLAY);
  decor.addView(overlay, new ViewGroup.LayoutParams(-1, -1));
  return true;
 }
}
