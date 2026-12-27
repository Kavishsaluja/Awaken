package app.awaken.rpg;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import android.widget.*;

/** Non-bypassable dark scrim spotlight with animated monochrome arrow pointing at a real target view. */
public final class SpotlightOverlayView extends FrameLayout {
 private final Paint scrimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
 private final Paint clearPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
 private final Paint ringPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
 private final Paint tickPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
 private final Paint arrowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
 private final Path arrowPath = new Path();
 private final RectF hole = new RectF();
 private final int[] targetLoc = new int[2];
 private final int[] selfLoc = new int[2];

 private View target;
 private boolean hasHole;
 private boolean arrowPointsUp;
 private float pulse;
 private float flashBoost;
 private ValueAnimator animator;
 private ValueAnimator flashAnim;

 private final LinearLayout card;
 private final TextView stepLabel;
 private final TextView messageLabel;
 private final TextView actionChip;
 private final Runnable onAdvance;
 private final ViewTreeObserver.OnPreDrawListener preDraw = () -> {
  updateGeometry();
  return true;
 };

 private int d(float n) { return SystemUi.dp(getContext(), n); }

 public SpotlightOverlayView(Context context, View target, String stepText, String message,
                             String chipText, Runnable onAdvance) {
  super(context);
  this.target = target;
  this.onAdvance = onAdvance;
  setWillNotDraw(false);
  setClickable(true);
  setFocusable(true);
  setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
  setContentDescription("Required setup step. " + message);

  scrimPaint.setColor(0xdc000000);
  scrimPaint.setStyle(Paint.Style.FILL);

  clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));

  ringPaint.setStyle(Paint.Style.STROKE);
  ringPaint.setColor(Color.WHITE);

  tickPaint.setStyle(Paint.Style.STROKE);
  tickPaint.setStrokeWidth(d(2));
  tickPaint.setStrokeCap(Paint.Cap.SQUARE);
  tickPaint.setColor(Color.WHITE);

  arrowPaint.setStyle(Paint.Style.STROKE);
  arrowPaint.setStrokeWidth(d(2.6f));
  arrowPaint.setStrokeCap(Paint.Cap.ROUND);
  arrowPaint.setStrokeJoin(Paint.Join.ROUND);
  arrowPaint.setColor(Color.WHITE);

  card = SystemUi.column(context);
  card.setPadding(d(14), d(11), d(14), d(11));
  GradientDrawable bg = new GradientDrawable();
  bg.setColor(0xf2080808);
  bg.setCornerRadius(d(14));
  bg.setStroke(d(1.2f), 0xddffffff);
  card.setBackground(bg);

  LinearLayout meta = SystemUi.row(context);
  stepLabel = SystemUi.label(context, stepText, 11, 0xffbcbcbc, true);
  stepLabel.setTypeface(AnimeStyle.enabled(context) ? AnimeStyle.display(context) : SystemUi.font(context, true));
  stepLabel.setLetterSpacing(.16f);
  meta.addView(stepLabel, new LinearLayout.LayoutParams(0, -2, 1));

  View dot = new View(context);
  GradientDrawable dd = new GradientDrawable();
  dd.setShape(GradientDrawable.OVAL);
  dd.setColor(Color.WHITE);
  dot.setBackground(dd);
  LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(d(6), d(6));
  dp.rightMargin = d(5);
  meta.addView(dot, dp);

  TextView req = SystemUi.label(context, "REQUIRED", 10, Color.WHITE, true);
  req.setLetterSpacing(.12f);
  meta.addView(req);
  card.addView(meta);

  SystemUi.gap(card, 5);

  LinearLayout bodyRow = SystemUi.row(context);
  bodyRow.setGravity(Gravity.CENTER_VERTICAL);
  messageLabel = SystemUi.label(context, message, 15, Color.WHITE, true);
  messageLabel.setMaxLines(2);
  bodyRow.addView(messageLabel, new LinearLayout.LayoutParams(0, -2, 1));

  if (chipText != null && !chipText.isEmpty() && onAdvance != null) {
   actionChip = SystemUi.label(context, chipText, 13, Color.BLACK, true);
   actionChip.setGravity(Gravity.CENTER);
   actionChip.setMinHeight(d(38));
   actionChip.setPadding(d(14), d(7), d(14), d(7));
   GradientDrawable cb = new GradientDrawable();
   cb.setColor(Color.WHITE);
   cb.setCornerRadius(d(10));
   actionChip.setBackground(new RippleDrawable(ColorStateList.valueOf(0x44000000), cb, null));
   actionChip.setOnClickListener(v -> {
    SystemUi.feedback(v);
    SystemAudio.play(context, R.raw.ui_tap);
    this.onAdvance.run();
   });
   LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(-2, -2);
   ap.leftMargin = d(12);
   bodyRow.addView(actionChip, ap);
  } else {
   actionChip = null;
  }
  card.addView(bodyRow);

  int maxW = Math.min(context.getResources().getDisplayMetrics().widthPixels - d(40), d(340));
  FrameLayout.LayoutParams cp = new FrameLayout.LayoutParams(maxW, -2);
  addView(card, cp);

  scrollTargetIntoView();
  startMotion();
 }

 private void scrollTargetIntoView() {
  if (target == null) return;
  ViewParent p = target.getParent();
  while (p != null) {
   if (p instanceof ScrollView) {
    final ScrollView sv = (ScrollView) p;
    final View t = target;
    sv.post(() -> {
     if (t.getParent() == null) return;
     Rect r = new Rect();
     t.getDrawingRect(r);
     try {
      sv.offsetDescendantRectToMyCoords(t, r);
      int y = Math.max(0, r.top - d(140));
      if (SystemUi.motion(getContext())) sv.smoothScrollTo(0, y);
      else sv.scrollTo(0, y);
     } catch (IllegalArgumentException ignored) {
     }
     updateGeometry();
    });
    break;
   }
   p = p.getParent();
  }
 }

 private void startMotion() {
  if (!SystemUi.motion(getContext())) {
   pulse = 0.5f;
   return;
  }
  animator = ValueAnimator.ofFloat(0f, 1f);
  animator.setDuration(1100);
  animator.setRepeatCount(ValueAnimator.INFINITE);
  animator.setRepeatMode(ValueAnimator.REVERSE);
  animator.setInterpolator(new DecelerateInterpolator(1.3f));
  animator.addUpdateListener(a -> {
   pulse = (Float) a.getAnimatedValue();
   invalidate();
  });
  animator.start();
 }

 public void pulseHint() {
  SystemUi.feedback(this);
  if (!SystemUi.motion(getContext())) return;
  if (flashAnim != null) flashAnim.cancel();
  flashAnim = ValueAnimator.ofFloat(1f, 0f);
  flashAnim.setDuration(380);
  flashAnim.addUpdateListener(a -> {
   flashBoost = (Float) a.getAnimatedValue();
   invalidate();
  });
  flashAnim.start();
  card.animate().cancel();
  card.setScaleX(.96f);
  card.setScaleY(.96f);
  card.animate().scaleX(1f).scaleY(1f).setDuration(220).setInterpolator(SystemMotion.EASE).start();
 }

 private void updateGeometry() {
  if (target == null || !target.isShown() || getWidth() == 0 || getHeight() == 0) {
   hasHole = false;
   card.setVisibility(INVISIBLE);
   invalidate();
   return;
  }
  target.getLocationInWindow(targetLoc);
  getLocationInWindow(selfLoc);
  float pad = d(6);
  float l = targetLoc[0] - selfLoc[0] - pad;
  float t = targetLoc[1] - selfLoc[1] - pad;
  float r = l + target.getWidth() + pad * 2;
  float b = t + target.getHeight() + pad * 2;
  l = Math.max(d(4), l);
  t = Math.max(d(4), t);
  r = Math.min(getWidth() - d(4), r);
  b = Math.min(getHeight() - d(4), b);
  if (r <= l || b <= t) {
   hasHole = false;
   card.setVisibility(INVISIBLE);
   return;
  }
  hole.set(l, t, r, b);
  hasHole = true;
  card.setVisibility(VISIBLE);

  int cardW = card.getWidth() > 0 ? card.getWidth() : Math.min(getWidth() - d(40), d(340));
  int cardH = card.getHeight() > 0 ? card.getHeight() : d(74);
  int safeTop = d(36);
  int safeBottom = d(28);
  if (getRootWindowInsets() != null) {
   WindowInsets wi = getRootWindowInsets();
   if (Build.VERSION.SDK_INT >= 35) {
    Insets z = wi.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
    safeTop = Math.max(safeTop, z.top + d(12));
    safeBottom = Math.max(safeBottom, z.bottom + d(12));
   } else {
    safeTop = Math.max(safeTop, wi.getSystemWindowInsetTop() + d(12));
    safeBottom = Math.max(safeBottom, wi.getSystemWindowInsetBottom() + d(12));
   }
  }

  float spaceAbove = hole.top - safeTop;
  float spaceBelow = (getHeight() - safeBottom) - hole.bottom;
  arrowPointsUp = spaceBelow >= spaceAbove;

  float arrowGap = d(44);
  float desiredX = hole.centerX() - cardW / 2f;
  float clampedX = Math.max(d(20), Math.min(getWidth() - d(20) - cardW, desiredX));
  float desiredY;
  if (arrowPointsUp) {
   desiredY = hole.bottom + arrowGap;
   desiredY = Math.min(getHeight() - safeBottom - cardH, desiredY);
  } else {
   desiredY = hole.top - arrowGap - cardH;
   desiredY = Math.max(safeTop, desiredY);
  }
  if (Math.abs(card.getTranslationX() - clampedX) > 0.5f) card.setTranslationX(clampedX);
  if (Math.abs(card.getTranslationY() - desiredY) > 0.5f) card.setTranslationY(desiredY);
  invalidate();
 }

 @Override protected void onAttachedToWindow() {
  super.onAttachedToWindow();
  getViewTreeObserver().addOnPreDrawListener(preDraw);
  post(this::updateGeometry);
 }

 @Override protected void onDetachedFromWindow() {
  if (getViewTreeObserver().isAlive()) getViewTreeObserver().removeOnPreDrawListener(preDraw);
  if (animator != null) { animator.cancel(); animator = null; }
  if (flashAnim != null) { flashAnim.cancel(); flashAnim = null; }
  card.animate().cancel();
  super.onDetachedFromWindow();
 }

 @Override protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
  super.onLayout(changed, left, top, right, bottom);
  updateGeometry();
 }

 @Override protected void dispatchDraw(Canvas canvas) {
  int w = getWidth(), h = getHeight();
  if (w > 0 && h > 0) {
   int saved = canvas.saveLayer(0, 0, w, h, null);
   canvas.drawRect(0, 0, w, h, scrimPaint);
   if (hasHole) {
    float radius = d(13);
    canvas.drawRoundRect(hole, radius, radius, clearPaint);
   }
   canvas.restoreToCount(saved);

   if (hasHole) {
    float radius = d(13);
    // Pulsing outer halo ring
    float expand = d(4) + pulse * d(6) + flashBoost * d(5);
    int haloAlpha = Math.min(255, (int) (70 + pulse * 115 + flashBoost * 110));
    ringPaint.setStrokeWidth(d(1.2f));
    ringPaint.setAlpha(haloAlpha);
    canvas.drawRoundRect(
     hole.left - expand, hole.top - expand, hole.right + expand, hole.bottom + expand,
     radius + expand * 0.6f, radius + expand * 0.6f, ringPaint);

    // Crisp inner solid white frame
    ringPaint.setStrokeWidth(d(1.8f));
    ringPaint.setAlpha(255);
    canvas.drawRoundRect(hole, radius, radius, ringPaint);

    // Manga angular corner ticks
    float tick = d(8);
    float o = d(2);
    canvas.drawLine(hole.left - o, hole.top + tick, hole.left - o, hole.top - o, tickPaint);
    canvas.drawLine(hole.left - o, hole.top - o, hole.left + tick, hole.top - o, tickPaint);
    canvas.drawLine(hole.right + o, hole.top + tick, hole.right + o, hole.top - o, tickPaint);
    canvas.drawLine(hole.right + o, hole.top - o, hole.right - tick, hole.top - o, tickPaint);
    canvas.drawLine(hole.left - o, hole.bottom - tick, hole.left - o, hole.bottom + o, tickPaint);
    canvas.drawLine(hole.left - o, hole.bottom + o, hole.left + tick, hole.bottom + o, tickPaint);
    canvas.drawLine(hole.right + o, hole.bottom - tick, hole.right + o, hole.bottom + o, tickPaint);
    canvas.drawLine(hole.right + o, hole.bottom + o, hole.right - tick, hole.bottom + o, tickPaint);

    // Animated pointer arrow connecting card -> highlighted control
    drawPointerArrow(canvas);
   }
  }
  super.dispatchDraw(canvas);
 }

 private void drawPointerArrow(Canvas canvas) {
  float cl = card.getTranslationX();
  float cw = card.getWidth() > 0 ? card.getWidth() : d(200);
  float cx = Math.max(cl + d(18), Math.min(cl + cw - d(18), hole.centerX()));
  float tipX = Math.max(hole.left + d(12), Math.min(hole.right - d(12), cx));
  float bounce = (pulse - 0.5f) * d(6) + flashBoost * (arrowPointsUp ? -d(4) : d(4));
  float head = d(9);
  float tipY, baseY;
  if (arrowPointsUp) {
   tipY = hole.bottom + d(9) + bounce;
   baseY = Math.max(tipY + d(18), card.getTranslationY() - d(5));
   if (baseY <= tipY + d(6)) return;
   arrowPath.reset();
   arrowPath.moveTo(cx, baseY);
   arrowPath.lineTo(tipX, tipY);
   arrowPath.moveTo(tipX - head, tipY + head);
   arrowPath.lineTo(tipX, tipY);
   arrowPath.lineTo(tipX + head, tipY + head);
  } else {
   tipY = hole.top - d(9) - bounce;
   baseY = Math.min(tipY - d(18), card.getTranslationY() + card.getHeight() + d(5));
   if (baseY >= tipY - d(6)) return;
   arrowPath.reset();
   arrowPath.moveTo(cx, baseY);
   arrowPath.lineTo(tipX, tipY);
   arrowPath.moveTo(tipX - head, tipY - head);
   arrowPath.lineTo(tipX, tipY);
   arrowPath.lineTo(tipX + head, tipY - head);
  }
  canvas.drawPath(arrowPath, arrowPaint);
 }

 private boolean insideCard(float x, float y) {
  if (actionChip == null || card.getVisibility() != VISIBLE) return false;
  float cl = card.getTranslationX(), ct = card.getTranslationY();
  return x >= cl && x <= cl + card.getWidth() && y >= ct && y <= ct + card.getHeight();
 }

 @Override public boolean dispatchTouchEvent(MotionEvent ev) {
  float x = ev.getX(), y = ev.getY();
  if (insideCard(x, y)) {
   return super.dispatchTouchEvent(ev);
  }
  if (hasHole && hole.contains(x, y)) {
   // Pass touches straight through the bright cutout to the real underlying UI control!
   return false;
  }
  if (ev.getActionMasked() == MotionEvent.ACTION_DOWN) {
   pulseHint();
  }
  // Swallow all events on the dimmed region — mandatory setup cannot be dismissed by tapping outside.
  return true;
 }
}
