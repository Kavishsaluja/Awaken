package app.awaken.rpg;

import android.app.*;
import android.content.*;
import android.graphics.Rect;
import android.os.*;
import android.view.*;
import android.accessibilityservice.AccessibilityService;
import java.io.*;
import java.util.*;

/** Real touchscreen injection, external resumed components and Android's global Home action. */
public final class LauncherTouchChecks extends Instrumentation {
 volatile LauncherActivity a; Throwable error; int checks; StringBuilder report=new StringBuilder();
 void ok(boolean value,String label){if(!value)throw new AssertionError(label);checks++;}
 void ui(Runnable work){error=null;runOnMainSync(()->{try{work.run();}catch(Throwable t){error=t;}});if(error!=null)throw new RuntimeException(error);}
 View desc(View v,String label){if(label.contentEquals(v.getContentDescription()==null?"":v.getContentDescription()))return v;if(v instanceof ViewGroup)for(int i=0;i<((ViewGroup)v).getChildCount();i++){View found=desc(((ViewGroup)v).getChildAt(i),label);if(found!=null)return found;}return null;}
 String resumed()throws Exception{try(ParcelFileDescriptor fd=getUiAutomation().executeShellCommand("dumpsys activity activities");InputStream in=new ParcelFileDescriptor.AutoCloseInputStream(fd);ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] b=new byte[8192];for(int n;(n=in.read(b))!=-1;)out.write(b,0,n);StringBuilder r=new StringBuilder();for(String line:out.toString("UTF-8").split("\n"))if(line.contains("mResumedActivity"))r.append(line);return r.toString();}}
 void foreground(String component)throws Exception{long until=SystemClock.elapsedRealtime()+60000;String top="";while(SystemClock.elapsedRealtime()<until){top=resumed();if(top.contains(component)){ok(true,"foreground "+component);return;}SystemClock.sleep(150);}throw new AssertionError("Expected "+component+"; actual "+top);}
 void ready(String label){final boolean[] ready={false};long until=SystemClock.elapsedRealtime()+60000;while(SystemClock.elapsedRealtime()<until){ui(()->{View v=desc(a.getWindow().getDecorView(),label);Rect r=new Rect();ready[0]=!a.loading&&a.hasWindowFocus()&&v!=null&&v.getGlobalVisibleRect(r)&&r.width()>20&&r.height()>20;});if(ready[0])return;SystemClock.sleep(150);}throw new AssertionError("Visible native touch target missing: "+label);}
 void tap(String label){ready(label);Rect r=new Rect();ui(()->ok(desc(a.getWindow().getDecorView(),label).getGlobalVisibleRect(r),"native target bounds "+label));long down=SystemClock.uptimeMillis();MotionEvent e=MotionEvent.obtain(down,down,MotionEvent.ACTION_DOWN,r.centerX(),r.centerY(),0);e.setSource(InputDevice.SOURCE_TOUCHSCREEN);sendPointerSync(e);e.recycle();SystemClock.sleep(70);e=MotionEvent.obtain(down,SystemClock.uptimeMillis(),MotionEvent.ACTION_UP,r.centerX(),r.centerY(),0);e.setSource(InputDevice.SOURCE_TOUCHSCREEN);sendPointerSync(e);e.recycle();}
 void home()throws Exception{ok(getUiAutomation().performGlobalAction(AccessibilityService.GLOBAL_ACTION_HOME),"Android global Home accepted");foreground("app.awaken.rpg/.LauncherActivity");ready("Apps");}
 void launch(String label,String component,String route)throws Exception{tap("Open "+label);foreground("app.awaken.launchprobe/."+component);report.append("PASS ").append(route).append(" touch → external ").append(component).append(" resumed; ");home();report.append("Android Home returned to Awaken\n");}
 public void onCreate(Bundle state){super.onCreate(state);start();}
 public void onStart(){Application application=(Application)getTargetContext().getApplicationContext();Application.ActivityLifecycleCallbacks observer=new Application.ActivityLifecycleCallbacks(){public void onActivityResumed(Activity v){if(v instanceof LauncherActivity)a=(LauncherActivity)v;}public void onActivityCreated(Activity v,Bundle b){}public void onActivityStarted(Activity v){}public void onActivityPaused(Activity v){}public void onActivityStopped(Activity v){}public void onActivitySaveInstanceState(Activity v,Bundle b){}public void onActivityDestroyed(Activity v){}};application.registerActivityLifecycleCallbacks(observer);Bundle result=new Bundle();int verdict=Activity.RESULT_CANCELED;Context c=getTargetContext();Store db=new Store(c);try{
  int xp=db.total();Set<String> pins=new HashSet<>();for(AppCatalog.Entry e:AppCatalog.load(c))if(e.label.equals("Probe Alpha")||e.label.equals("Probe Beta"))pins.add(e.component.flattenToString());ok(pins.size()==2,"two actual external launch fixtures");
  c.getSharedPreferences("awaken",0).edit().putBoolean("launcher_intro",true).putBoolean("routine_setup_v1_seen",true).putBoolean("motion",false).putBoolean("system_sound",false).putBoolean("dock_initialized",true).putStringSet("dock",pins).commit();QuestGuard.prefs(c).edit().putBoolean("enabled",false).commit();
  ActivityMonitor monitor=addMonitor(LauncherActivity.class.getName(),null,false);c.startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).setClass(c,LauncherActivity.class).putExtra("page","home").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK));a=(LauncherActivity)monitor.waitForActivityWithTimeout(60000);removeMonitor(monitor);ok(a!=null,"native Home opens");ready("Open Probe Alpha");
  launch("Probe Alpha","ProbeAlpha","dock");launch("Probe Beta","ProbeBeta","dock");
  for(String[] entry:new String[][]{{"Probe Alpha","ProbeAlpha"},{"Probe Beta","ProbeBeta"}}){ui(()->{a.openPage("apps");a.search.setText("Probe");});launch(entry[0],entry[1],"vault");}
  ui(()->{c.getSharedPreferences("awaken",0).edit().putBoolean("motion",true).commit();a.render();});launch("Probe Beta","ProbeBeta","motion-enabled dock");
  ok(db.total()==xp,"external launching never creates XP");ok(MainActivity.BG==android.graphics.Color.BLACK&&MainActivity.CYAN==android.graphics.Color.WHITE,"retained tracker uses monochrome palette");
  result.putString("stream",report+"PASS "+checks+" REAL TOUCH / EXTERNAL COMPONENT / DEFAULT HOME CHECKS; 5 launches\n");verdict=Activity.RESULT_OK;
 }catch(Throwable t){result.putString("stream",report+"FAILED after "+checks+" "+android.util.Log.getStackTraceString(t));}finally{application.unregisterActivityLifecycleCallbacks(observer);c.getSharedPreferences("awaken",0).edit().putBoolean("motion",false).commit();if(a!=null)runOnMainSync(a::finish);db.close();}finish(verdict,result);}
}
