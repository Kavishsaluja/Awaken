package app.awaken.rpg;

import android.app.*;
import android.app.role.RoleManager;
import android.content.*;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.*;
import android.graphics.drawable.*;
import android.os.*;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import java.util.*;

/** Visual, low-text walkthrough of Awaken 10.2 with original monochrome manga artwork. */
public final class TutorialActivity extends Activity {
 private static final class Slide {
  final String code, title, tagline, actionLabel, target;
  final int heroRes, badgeRes;
  final String badgeVector;
  final String[] chipIcons, chipLabels;
  Slide(String code, int heroRes, int badgeRes, String badgeVector, String title, String tagline,
        String[] chipIcons, String[] chipLabels, String actionLabel, String target) {
   this.code = code;
   this.heroRes = heroRes;
   this.badgeRes = badgeRes;
   this.badgeVector = badgeVector;
   this.title = title;
   this.tagline = tagline;
   this.chipIcons = chipIcons;
   this.chipLabels = chipLabels;
   this.actionLabel = actionLabel;
   this.target = target;
  }
 }

 private static final Slide[] SLIDES = {
  new Slide("01", R.drawable.tut_img_home, R.drawable.tut_ico_home, "home",
   "HOME", "Swipe for Today.",
   new String[]{"history", "journal", "apps"},
   new String[]{"Clock", "Today", "Dock"},
   "Set Default", "default_home"),
  new Slide("02", R.drawable.tut_img_apps, 0, "apps",
   "APPS", "Orbit. Wobble. Pin.",
   new String[]{"search", "motion", "apps"},
   new String[]{"Search", "Motion", "Pin 4"},
   "Open Apps  \u2197", "apps"),
  new Slide("03", R.drawable.tut_img_quests, R.drawable.tut_ico_quests, "quest",
   "QUESTS", "Plan. Clear. Track.",
   new String[]{"journal", "water", "strength"},
   new String[]{"Routine", "Water", "Library"},
   "Open Quests  \u2197", "quests"),
  new Slide("04", R.drawable.tut_img_camera, 0, "camera",
   "CAMERA", "On-device pose coach.",
   new String[]{"camera", "shield", "quest"},
   new String[]{"12 Modes", "Offline", "Self Log"},
   "Try Trainer  \u2197", "trainer"),
  new Slide("05", R.drawable.tut_img_guard, R.drawable.tut_ico_guard, "shield",
   "GUARD", "Earn back apps.",
   new String[]{"apps", "shield", "warning"},
   new String[]{"Link App", "Sealed", "15m Break"},
   "App Rules  \u2197", "rules"),
  new Slide("06", R.drawable.tut_img_arise, 0, "star",
   "ARISE", "Lock scene. Level up.",
   new String[]{"wallpaper", "star", "backup"},
   new String[]{"Lock Art", "XP & Rank", "Backup"},
   "Lock Scene  \u2197", "lock")
 };

 private final List<Bitmap> ownedBitmaps = new ArrayList<>();
 private final List<ImageView> boundImages = new ArrayList<>();
 private final List<View> topSegments = new ArrayList<>();
 private final List<View> dotViews = new ArrayList<>();
 private SharedPreferences prefs;
 private HomePager pager;
 private TextView counterView, skipButton, prevButton, nextButton, defaultHomeChip;
 private SystemVfxView vfx;
 private int current;
 private boolean ariseBurstShown;
 private boolean mandatory;

 private int d(float n) { return SystemUi.dp(this, n); }

 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  prefs = getSharedPreferences("awaken", 0);
  mandatory = getIntent().getBooleanExtra("mandatory", false);
  SystemAudio.init(this);
  SystemMotion.window(this);
  if (state != null) {
   current = Math.max(0, Math.min(SLIDES.length - 1, state.getInt("page", 0)));
   ariseBurstShown = state.getBoolean("ariseBurst", false);
  }
  getWindow().setStatusBarColor(Color.BLACK);
  getWindow().setNavigationBarColor(Color.BLACK);
  getWindow().getDecorView().setSystemUiVisibility(
   View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
  if (Build.VERSION.SDK_INT >= 29) getWindow().setNavigationBarContrastEnforced(false);

  FrameLayout frame = new FrameLayout(this);
  frame.setBackgroundColor(Color.BLACK);

  vfx = new SystemVfxView(this);
  vfx.setActive(true);
  frame.addView(vfx, new FrameLayout.LayoutParams(-1, -1));

  LinearLayout root = SystemUi.column(this);
  root.setPadding(d(20), d(32), d(20), d(16));
  root.setOnApplyWindowInsetsListener((v, insets) -> {
   int l, r, t, b;
   if (Build.VERSION.SDK_INT >= 35) {
    Insets z = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
    l = z.left; r = z.right; t = z.top; b = z.bottom;
   } else {
    l = insets.getSystemWindowInsetLeft();
    r = insets.getSystemWindowInsetRight();
    t = insets.getSystemWindowInsetTop();
    b = insets.getSystemWindowInsetBottom();
    if (Build.VERSION.SDK_INT >= 28 && insets.getDisplayCutout() != null) {
     DisplayCutout c = insets.getDisplayCutout();
     l = Math.max(l, c.getSafeInsetLeft());
     r = Math.max(r, c.getSafeInsetRight());
     t = Math.max(t, c.getSafeInsetTop());
     b = Math.max(b, c.getSafeInsetBottom());
    }
   }
   v.setPadding(d(20) + l, d(10) + t, d(20) + r, d(14) + b);
   return insets;
  });

  root.addView(buildHeader());
  SystemUi.gap(root, 12);

  pager = new HomePager(this, this::onSlideSelected);
  pager.setContentDescription("Awaken visual tutorial. Swipe left or right between 6 slides.");
  for (int i = 0; i < SLIDES.length; i++) pager.addView(buildSlide(SLIDES[i], i));
  root.addView(pager, new LinearLayout.LayoutParams(-1, 0, 1));

  SystemUi.gap(root, 10);
  root.addView(buildFooter());

  frame.addView(root, new FrameLayout.LayoutParams(-1, -1));
  setContentView(frame);
  root.requestApplyInsets();
  pager.showPage(current, false);
  syncChrome(current);
  SystemMotion.enterPage(root);
 }

 private View buildHeader() {
  LinearLayout bar = SystemUi.row(this);
  bar.setMinimumHeight(d(48));

  AwakenMarkView crest = new AwakenMarkView(this);
  bar.addView(crest, new LinearLayout.LayoutParams(d(18), d(24)));
  crest.reveal();

  counterView = SystemUi.label(this, "01 / 06", 12, SystemUi.MUTED, true);
  counterView.setTypeface(AnimeStyle.enabled(this) ? AnimeStyle.display(this) : SystemUi.font(this, true));
  counterView.setLetterSpacing(.16f);
  LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-2, -2);
  cp.leftMargin = d(10);
  bar.addView(counterView, cp);

  LinearLayout track = SystemUi.row(this);
  track.setGravity(Gravity.CENTER);
  topSegments.clear();
  for (int i = 0; i < SLIDES.length; i++) {
   View seg = new View(this);
   GradientDrawable gd = new GradientDrawable();
   gd.setCornerRadius(d(2));
   gd.setColor(0xff2a2a2a);
   seg.setBackground(gd);
   LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(0, d(2), 1);
   if (i > 0) sp.leftMargin = d(4);
   track.addView(seg, sp);
   topSegments.add(seg);
  }
  LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0, d(20), 1);
  tp.leftMargin = d(14);
  tp.rightMargin = d(12);
  bar.addView(track, tp);

  skipButton = SystemUi.label(this, "Skip", 13, SystemUi.MUTED, true);
  skipButton.setGravity(Gravity.CENTER);
  skipButton.setMinHeight(d(48));
  skipButton.setMinWidth(d(48));
  skipButton.setPadding(d(10), 0, d(4), 0);
  skipButton.setContentDescription("Skip tutorial");
  skipButton.setBackground(new RippleDrawable(ColorStateList.valueOf(0x33ffffff), null, null));
  SystemUi.press(skipButton);
  skipButton.setOnClickListener(v -> {
   if (mandatory) return;
   SystemUi.feedback(v);
   SystemAudio.play(this, R.raw.ui_tap);
   completeAndClose(false);
  });
  if (mandatory) {
   skipButton.setVisibility(View.INVISIBLE);
   skipButton.setEnabled(false);
  }
  bar.addView(skipButton);
  return bar;
 }

 private View buildSlide(Slide s, int index) {
  ScrollView scroll = new ScrollView(this);
  scroll.setFillViewport(true);
  scroll.setVerticalScrollBarEnabled(false);

  LinearLayout page = SystemUi.column(this);
  page.setGravity(Gravity.CENTER_VERTICAL);
  page.setPadding(0, d(4), 0, d(8));

  int screenH = getResources().getConfiguration().screenHeightDp;
  float fontScale = getResources().getConfiguration().fontScale;
  int heroH = Math.max(196, Math.min(340, (int) (screenH * (fontScale > 1.15f ? 0.30f : 0.40f))));

  // Hero artwork panel
  FrameLayout stage = new FrameLayout(this);
  stage.setBackground(AnimeStyle.enabled(this) ? new MangaPanel(this, true) : TrainingUi.surface(this, false));
  stage.setPadding(d(10), d(10), d(10), d(10));
  stage.setContentDescription(s.title + " visual preview");

  ImageView hero = new ImageView(this);
  hero.setScaleType(ImageView.ScaleType.FIT_CENTER);
  hero.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
  Bitmap bmp = decodeAsset(s.heroRes);
  if (bmp != null) {
   hero.setImageBitmap(bmp);
   boundImages.add(hero);
  }
  stage.addView(hero, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
  stage.setOnClickListener(v -> {
   SystemUi.feedback(v);
   if (SystemUi.motion(this)) {
    hero.animate().cancel();
    hero.setScaleX(.96f);
    hero.setScaleY(.96f);
    hero.animate().scaleX(1f).scaleY(1f).setDuration(240).setInterpolator(SystemMotion.EASE).start();
   }
  });
  page.addView(stage, new LinearLayout.LayoutParams(-1, d(heroH)));

  SystemUi.gap(page, 20);

  // Pillar icon badge + bold display title + short 3-4 word tagline
  LinearLayout titleRow = SystemUi.row(this);
  titleRow.setGravity(Gravity.CENTER_VERTICAL);

  FrameLayout badge = new FrameLayout(this);
  GradientDrawable bg = new GradientDrawable();
  bg.setColor(0xff0b0b0b);
  bg.setCornerRadius(d(12));
  bg.setStroke(d(1), 0xff3b3b3b);
  badge.setBackground(bg);
  badge.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
  if (s.badgeRes != 0) {
   Bitmap ico = decodeAsset(s.badgeRes);
   if (ico != null) {
    ImageView iv = new ImageView(this);
    iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
    iv.setImageBitmap(ico);
    boundImages.add(iv);
    badge.addView(iv, new FrameLayout.LayoutParams(d(30), d(30), Gravity.CENTER));
   } else {
    badge.addView(new NeonIcon(this, s.badgeVector, Color.WHITE, false),
     new FrameLayout.LayoutParams(d(26), d(26), Gravity.CENTER));
   }
  } else {
   badge.addView(new NeonIcon(this, s.badgeVector, Color.WHITE, false),
    new FrameLayout.LayoutParams(d(26), d(26), Gravity.CENTER));
  }
  titleRow.addView(badge, new LinearLayout.LayoutParams(d(50), d(50)));

  LinearLayout words = SystemUi.column(this);
  TextView heading = SystemUi.label(this, s.title, 36, Color.WHITE, true);
  heading.setTypeface(AnimeStyle.enabled(this) ? AnimeStyle.display(this) : SystemUi.font(this, true));
  heading.setLetterSpacing(.03f);
  heading.setIncludeFontPadding(false);
  words.addView(heading);
  SystemUi.gap(words, 2);
  TextView sub = SystemUi.label(this, s.tagline, 14, SystemUi.MUTED, false);
  sub.setMaxLines(2);
  words.addView(sub);

  LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(0, -2, 1);
  wp.leftMargin = d(14);
  titleRow.addView(words, wp);
  page.addView(titleRow);

  SystemUi.gap(page, 18);

  // Three compact visual icon micro-pills (zero sentences!)
  LinearLayout pills = SystemUi.row(this);
  for (int i = 0; i < 3; i++) {
   LinearLayout chip = SystemUi.column(this);
   chip.setGravity(Gravity.CENTER);
   chip.setPadding(d(6), d(12), d(6), d(11));
   GradientDrawable cg = new GradientDrawable();
   cg.setColor(0xff090909);
   cg.setCornerRadius(d(12));
   cg.setStroke(d(1), 0xff282828);
   chip.setBackground(cg);
   chip.addView(new NeonIcon(this, s.chipIcons[i], Color.WHITE, false),
    new LinearLayout.LayoutParams(d(22), d(22)));
   SystemUi.gap(chip, 7);
   TextView label = SystemUi.label(this, s.chipLabels[i], 12, 0xffeeeeee, true);
   label.setGravity(Gravity.CENTER);
   label.setMaxLines(1);
   chip.addView(label);
   LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(0, -2, 1);
   if (i > 0) cp.leftMargin = d(8);
   pills.addView(chip, cp);
  }
  page.addView(pills);

  SystemUi.gap(page, 16);

  // Single unobtrusive quick-try shortcut chip (hidden during mandatory setup tour)
  if (!mandatory) {
   TextView tryBtn = SystemUi.label(this, s.actionLabel, 13, Color.WHITE, true);
   tryBtn.setGravity(Gravity.CENTER);
   tryBtn.setMinHeight(d(46));
   tryBtn.setPadding(d(18), d(10), d(18), d(10));
   GradientDrawable tb = new GradientDrawable();
   tb.setColor(Color.BLACK);
   tb.setCornerRadius(d(24));
   tb.setStroke(d(1), 0xff4a4a4a);
   tryBtn.setBackground(new RippleDrawable(ColorStateList.valueOf(0x33ffffff), tb, null));
   SystemUi.press(tryBtn);
   if (index == 0) {
    defaultHomeChip = tryBtn;
    updateDefaultHomeChip();
   }
   tryBtn.setOnClickListener(v -> {
    SystemUi.feedback(v);
    SystemAudio.play(this, R.raw.ui_tap);
    openTarget(s.target);
   });
   LinearLayout actionWrap = SystemUi.row(this);
   actionWrap.setGravity(Gravity.CENTER_VERTICAL);
   actionWrap.addView(tryBtn, new LinearLayout.LayoutParams(-2, -2));
   page.addView(actionWrap);
  }

  scroll.addView(page, new ScrollView.LayoutParams(-1, -1));
  return scroll;
 }

 private View buildFooter() {
  LinearLayout bar = SystemUi.row(this);
  bar.setGravity(Gravity.CENTER_VERTICAL);

  prevButton = SystemUi.label(this, "\u2039", 28, Color.WHITE, false);
  prevButton.setGravity(Gravity.CENTER);
  prevButton.setContentDescription("Previous slide");
  GradientDrawable pb = new GradientDrawable();
  pb.setColor(Color.BLACK);
  pb.setCornerRadius(d(12));
  pb.setStroke(d(1), 0xff363636);
  prevButton.setBackground(new RippleDrawable(ColorStateList.valueOf(0x33ffffff), pb, null));
  SystemUi.press(prevButton);
  prevButton.setOnClickListener(v -> {
   if (current <= 0) return;
   SystemUi.feedback(v);
   SystemAudio.play(this, R.raw.ui_tap);
   pager.showPage(current - 1, true);
  });
  bar.addView(prevButton, new LinearLayout.LayoutParams(d(48), d(50)));

  // Tappable step indicators
  LinearLayout dots = SystemUi.row(this);
  dots.setGravity(Gravity.CENTER);
  dotViews.clear();
  for (int i = 0; i < SLIDES.length; i++) {
   final int index = i;
   FrameLayout hit = new FrameLayout(this);
   hit.setContentDescription("Go to slide " + (i + 1) + ", " + SLIDES[i].title);
   hit.setOnClickListener(v -> {
    if (index == current) return;
    SystemUi.feedback(v);
    SystemAudio.play(this, R.raw.ui_tap);
    pager.showPage(index, true);
   });
   View dot = new View(this);
   hit.addView(dot, new FrameLayout.LayoutParams(d(6), d(6), Gravity.CENTER));
   dotViews.add(dot);
   dots.addView(hit, new LinearLayout.LayoutParams(0, d(48), 1));
  }
  LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(0, d(48), 1);
  dp.leftMargin = d(4);
  dp.rightMargin = d(4);
  bar.addView(dots, dp);

  nextButton = TrainingUi.button(this, "Next  \u2192", true, () -> {
   if (current < SLIDES.length - 1) {
    pager.showPage(current + 1, true);
   } else {
    completeAndClose(true);
   }
  });
  nextButton.setMinWidth(d(104));
  nextButton.setMinimumHeight(d(50));
  bar.addView(nextButton, new LinearLayout.LayoutParams(-2, d(50)));
  return bar;
 }

 private void onSlideSelected(int index) {
  current = index;
  syncChrome(index);
  if (index == SLIDES.length - 1 && !ariseBurstShown && vfx != null
      && SystemUi.motion(this) && prefs.getBoolean("effects", true)) {
   ariseBurstShown = true;
   vfx.burst();
  }
 }

 private void syncChrome(int index) {
  if (counterView != null) {
   counterView.setText(SLIDES[index].code + " / 0" + SLIDES.length);
  }
  for (int i = 0; i < topSegments.size(); i++) {
   GradientDrawable gd = new GradientDrawable();
   gd.setCornerRadius(d(2));
   gd.setColor(i <= index ? Color.WHITE : 0xff2c2c2c);
   topSegments.get(i).setBackground(gd);
  }
  for (int i = 0; i < dotViews.size(); i++) {
   View dot = dotViews.get(i);
   boolean active = i == index;
   FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) dot.getLayoutParams();
   lp.width = d(active ? 18 : 6);
   lp.height = d(6);
   dot.setLayoutParams(lp);
   GradientDrawable gd = new GradientDrawable();
   gd.setCornerRadius(d(3));
   gd.setColor(active ? Color.WHITE : i < index ? 0xff8a8a8a : 0xff3b3b3b);
   dot.setBackground(gd);
  }
  if (prevButton != null) {
   boolean canBack = index > 0;
   prevButton.setEnabled(canBack);
   prevButton.setAlpha(canBack ? 1f : .26f);
  }
  boolean last = index == SLIDES.length - 1;
  if (nextButton != null) {
   nextButton.setText(last ? "Start" : "Next  \u2192");
   nextButton.setContentDescription(last ? "Finish tutorial and start Awaken" : "Next slide");
  }
  if (skipButton != null && !mandatory) {
   skipButton.setText(last ? "Done" : "Skip");
   skipButton.setContentDescription(last ? "Done" : "Skip tutorial");
  }
 }

 private void openTarget(String target) {
  prefs.edit().putBoolean("tutorial_seen", true).apply();
  if ("default_home".equals(target)) {
   chooseHome();
   return;
  }
  Intent intent;
  switch (target) {
   case "apps":
    intent = new Intent(this, LauncherActivity.class).putExtra("page", "apps");
    break;
   case "quests":
    intent = new Intent(this, LauncherActivity.class).putExtra("page", "quests");
    break;
   case "rules":
    intent = new Intent(this, LauncherActivity.class).putExtra("page", "rules");
    break;
   case "trainer":
    intent = new Intent(this, TrainerHubActivity.class);
    break;
   case "lock":
    intent = new Intent(this, LockSceneSettingsActivity.class);
    break;
   default:
    completeAndClose(false);
    return;
  }
  setResult(RESULT_OK);
  startActivity(intent);
  finish();
 }

 private boolean isHome() {
  try {
   if (Build.VERSION.SDK_INT >= 29) {
    RoleManager m = getSystemService(RoleManager.class);
    return m != null && m.isRoleHeld(RoleManager.ROLE_HOME);
   }
   ResolveInfo info = getPackageManager().resolveActivity(
    new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME),
    PackageManager.MATCH_DEFAULT_ONLY);
   return info != null && info.activityInfo != null
    && info.activityInfo.packageName.equals(getPackageName());
  } catch (Exception e) {
   return false;
  }
 }

 private void updateDefaultHomeChip() {
  if (defaultHomeChip == null) return;
  boolean home = isHome();
  defaultHomeChip.setText(home ? "Default Active  \u2713" : "Set Default");
  defaultHomeChip.setContentDescription(home ? "Awaken is default Home" : "Set Awaken as default Home");
 }

 private void chooseHome() {
  try {
   if (Build.VERSION.SDK_INT >= 29) {
    RoleManager m = getSystemService(RoleManager.class);
    if (m != null && m.isRoleAvailable(RoleManager.ROLE_HOME) && !m.isRoleHeld(RoleManager.ROLE_HOME)) {
     startActivityForResult(m.createRequestRoleIntent(RoleManager.ROLE_HOME), 44);
     return;
    }
   }
   startActivity(new Intent(Settings.ACTION_HOME_SETTINGS));
  } catch (Exception e) {
   Toast.makeText(this, "Settings \u2192 Default apps \u2192 Home app \u2192 Awaken", Toast.LENGTH_LONG).show();
  }
 }

 private void completeAndClose(boolean celebrate) {
  if (mandatory) SetupCoach.markComplete(this);
  else prefs.edit().putBoolean("tutorial_seen", true).apply();
  if (celebrate) SystemAudio.play(this, R.raw.system_rank);
  setResult(RESULT_OK);
  finish();
 }

 private Bitmap decodeAsset(int resId) {
  try {
   BitmapFactory.Options o = new BitmapFactory.Options();
   o.inScaled = false;
   Bitmap b = BitmapFactory.decodeResource(getResources(), resId, o);
   if (b != null) ownedBitmaps.add(b);
   return b;
  } catch (Exception | OutOfMemoryError e) {
   return null;
  }
 }

 @Override protected void onActivityResult(int req, int result, Intent data) {
  super.onActivityResult(req, result, data);
  if (req == 44) updateDefaultHomeChip();
 }

 @Override protected void onSaveInstanceState(Bundle out) {
  super.onSaveInstanceState(out);
  out.putInt("page", current);
  out.putBoolean("ariseBurst", ariseBurstShown);
 }

 @Override protected void onResume() {
  super.onResume();
  if (vfx != null) vfx.setActive(true);
  updateDefaultHomeChip();
 }

 @Override protected void onPause() {
  if (pager != null) pager.stop();
  if (vfx != null) vfx.setActive(false);
  super.onPause();
 }

 @Override public void onBackPressed() {
  if (pager != null && current > 0) {
   pager.showPage(current - 1, true);
   return;
  }
  if (mandatory) {
   SystemUi.feedback(nextButton);
   if (SystemUi.motion(this) && nextButton != null) {
    nextButton.animate().cancel();
    nextButton.setScaleX(.94f);
    nextButton.setScaleY(.94f);
    nextButton.animate().scaleX(1f).scaleY(1f).setDuration(200).setInterpolator(SystemMotion.EASE).start();
   }
   Toast.makeText(this, "Swipe through to finish setup", Toast.LENGTH_SHORT).show();
   return;
  }
  completeAndClose(false);
 }

 @Override protected void onDestroy() {
  if (pager != null) pager.stop();
  if (vfx != null) vfx.setActive(false);
  for (ImageView iv : boundImages) iv.setImageDrawable(null);
  boundImages.clear();
  for (Bitmap b : ownedBitmaps) if (!b.isRecycled()) b.recycle();
  ownedBitmaps.clear();
  super.onDestroy();
 }
}
