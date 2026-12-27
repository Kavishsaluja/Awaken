package app.awaken.rpg;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.*;
import android.view.animation.PathInterpolator;
import android.widget.ScrollView;

/** Two real home surfaces. Horizontal gestures never consume vertical widget scrolling. */
public final class HomePager extends ViewGroup {
 public interface Listener { void selected(int page); }
 private final int slop;
 private final Listener listener;
 private int selected;
 private float downX,downY,lastX;
 private boolean dragging;
 private ValueAnimator settle;
 public HomePager(Context context,Listener listener){
  super(context);this.listener=listener;slop=ViewConfiguration.get(context).getScaledTouchSlop();
  setClipChildren(true);setClipToPadding(true);setContentDescription("Home pages. Swipe left for Today, right for Sanctuary.");
 }
 public int currentPage(){return selected;}
 public boolean atVerticalEdge(){
  View v=getChildCount()>selected?getChildAt(selected):null;
  return v!=null&&!v.canScrollVertically(1)&&!v.canScrollVertically(-1);
 }
 public void showPage(int page,boolean animate){
  selected=Math.max(0,Math.min(getChildCount()-1,page));
  if(settle!=null){settle.cancel();settle=null;}
  int target=selected*getWidth();
  if(animate&&SystemUi.motion(getContext())&&getWidth()>0){
   settle=ValueAnimator.ofInt(getScrollX(),target);settle.setDuration(280);
   settle.setInterpolator(new PathInterpolator(.2f,.8f,.2f,1));
   settle.addUpdateListener(a->{scrollTo((Integer)a.getAnimatedValue(),0);transform();});settle.start();
  }else{scrollTo(target,0);transform();}
  if(listener!=null)listener.selected(selected);
  for(int i=0;i<getChildCount();i++)getChildAt(i).setImportantForAccessibility(i==selected?IMPORTANT_FOR_ACCESSIBILITY_AUTO:IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS);
 }
 public void stop(){if(settle!=null){settle.cancel();settle=null;}dragging=false;scrollTo(selected*getWidth(),0);transform();}
 private void transform(){
  float width=Math.max(1,getWidth());boolean motion=SystemUi.motion(getContext());
  for(int i=0;i<getChildCount();i++){
   View v=getChildAt(i);float distance=Math.min(1,Math.abs(i-getScrollX()/width));
   v.setAlpha(motion?1-distance*.32f:1);v.setScaleY(motion?1-distance*.035f:1);
  }
 }
 @Override protected void onMeasure(int ws,int hs){
  int width=MeasureSpec.getSize(ws),height=MeasureSpec.getSize(hs);setMeasuredDimension(width,height);
  for(int i=0;i<getChildCount();i++)getChildAt(i).measure(MeasureSpec.makeMeasureSpec(width,MeasureSpec.EXACTLY),MeasureSpec.makeMeasureSpec(height,MeasureSpec.EXACTLY));
 }
 @Override protected void onLayout(boolean changed,int left,int top,int right,int bottom){
  for(int i=0;i<getChildCount();i++)getChildAt(i).layout(i*getWidth(),0,(i+1)*getWidth(),getHeight());
  if(!dragging){scrollTo(selected*getWidth(),0);transform();}
 }
 @Override public boolean onInterceptTouchEvent(MotionEvent e){
  switch(e.getActionMasked()){
   case MotionEvent.ACTION_DOWN: downX=lastX=e.getX();downY=e.getY();dragging=false;break;
   case MotionEvent.ACTION_MOVE:
    if(Math.abs(e.getX()-downX)>slop&&Math.abs(e.getX()-downX)>Math.abs(e.getY()-downY)*1.4f){
     dragging=true;if(settle!=null)settle.cancel();dragTo(e.getX());getParent().requestDisallowInterceptTouchEvent(true);return true;
    }break;
   case MotionEvent.ACTION_UP:case MotionEvent.ACTION_CANCEL:dragging=false;break;
  }return false;
 }
 private void dragTo(float x){float next=getScrollX()+lastX-x;scrollTo((int)Math.max(0,Math.min((getChildCount()-1)*getWidth(),next)),0);lastX=x;transform();}
 @Override public boolean onTouchEvent(MotionEvent e){
  switch(e.getActionMasked()){
   case MotionEvent.ACTION_DOWN:downX=lastX=e.getX();downY=e.getY();return true;
   case MotionEvent.ACTION_MOVE:
    dragging=true;dragTo(e.getX());return true;
   case MotionEvent.ACTION_UP:
    dragging=false;float dx=e.getX()-downX;int page=Math.round(getScrollX()/(float)Math.max(1,getWidth()));
    if(Math.abs(dx)>getWidth()*.16f)page=selected+(dx<0?1:-1);
    showPage(page,true);getParent().requestDisallowInterceptTouchEvent(false);performClick();return true;
   case MotionEvent.ACTION_CANCEL:dragging=false;showPage(selected,true);getParent().requestDisallowInterceptTouchEvent(false);return true;
  }return true;
 }
 @Override public boolean performClick(){super.performClick();return true;}
 @Override protected void onDetachedFromWindow(){stop();super.onDetachedFromWindow();}
}
