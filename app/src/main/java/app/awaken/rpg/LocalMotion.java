package app.awaken.rpg;
import java.util.*;
/** On-device 2D movement rules over fresh model landmarks. Not a universal form classifier. */
public final class LocalMotion {
 public static final long MAX_GAP=1000,MAX_RESULT_AGE=1500;
 public static final String RULES="motion-rules-v3-accessible";
 public static final class ObjectBox {public final String label;public final float score,left,top,right,bottom;public ObjectBox(String l,float s,float x,float y,float r,float b){label=l;score=s;left=x;top=y;right=r;bottom=b;}}
 public static final class Frame {public final String detector;public final float[][] points;public final float aspect;public final List<ObjectBox> objects;public Frame(float[][] p,float a,List<ObjectBox> o){this(p,a,o,"fixture");}public Frame(float[][] p,float a,List<ObjectBox> o,String model){detector=model;points=p;aspect=a;objects=o==null?Collections.emptyList():o;}}
 public static final class Snapshot {public final String kind,model;public final int requiredSeconds,requiredReps,reps,frames,formScore,scoredReps;public final long observedMs,lastFrame;public final boolean complete;Snapshot(LocalMotion m){model=m.detector;kind=m.task.id;requiredSeconds=m.seconds;requiredReps=m.requiredReps;reps=m.reps;frames=m.acceptedFrames;observedMs=m.observedMs;lastFrame=m.lastFrame;complete=m.complete();formScore=m.averageFormScore();scoredReps=m.scoredReps;}}
 public final LocalTask task;public final int seconds,requiredReps;
 public long observedMs;public int reps,acceptedFrames,rejectedReps,event;
 long lastFrame=-1,validSince=-1,phaseSince=-1,cycleStart=-1;String candidate="";int stage;boolean excursion;
 public String detector="none";public String status="READY",feedback="Step into view.",code="frame",phase="WAITING",metrics="No measurements yet",lastRep="";
 public int formScore=-1,lastRepScore=-1,scoredReps;public String formIssue="";double framePenalty,repScoreSum,holdScoreSum,cycleQuality;int holdScores,cycleQualityFrames;double lowPrimary=Double.POSITIVE_INFINITY,highPrimary=Double.NEGATIVE_INFINITY,lowSecondary=Double.POSITIVE_INFINITY,highSecondary=Double.NEGATIVE_INFINITY;
 public boolean visible,valid;public int[] faultJoints=new int[0];public double primary=Double.NaN,secondary=Double.NaN;
 public LocalMotion(String kind,int seconds,int reps){task=LocalTask.get(kind);if(task==null||seconds<0||seconds>7200||(seconds<10&&!(seconds==0&&reps>0))||reps<0||reps>200||(task.repetitions&&reps<1)||(!task.repetitions&&reps!=0))throw new IllegalArgumentException("Invalid local objective");this.seconds=seconds;requiredReps=reps;}
 void resetQualityCycle(){cycleQuality=0;cycleQualityFrames=0;lowPrimary=lowSecondary=Double.POSITIVE_INFINITY;highPrimary=highSecondary=Double.NEGATIVE_INFINITY;}
 void resetCycle(){resetQualityCycle();phaseSince=-1;stage=0;candidate="";cycleStart=-1;excursion=false;}
 public void interrupt(){validSince=-1;resetCycle();lastFrame=-1;valid=false;visible=false;formScore=-1;formIssue="";status="PAUSED";phase="WAITING";metrics="No fresh measurement";code="frame";faultJoints=new int[0];}
 public Snapshot snapshot(){return new Snapshot(this);}
 public boolean complete(){return acceptedFrames>=8&&observedMs>=seconds*1000L&&reps>=requiredReps;}
 public boolean observe(long captured,long now,Frame f){
  long delta=lastFrame<0?0:captured-lastFrame;
  if(captured<0||captured<=lastFrame||now<captured||now-captured>MAX_RESULT_AGE){interrupt();feedback="Frame too old. Progress paused.";code="stale";return false;}
  if(delta>MAX_GAP){interrupt();delta=0;}
  lastFrame=captured;visible=false;valid=false;primary=secondary=Double.NaN;formIssue="";framePenalty=0;formScore=-1;faultJoints=new int[0];metrics="Waiting for landmarks";
  if(f!=null){if(!detector.equals(f.detector)){validSince=-1;resetCycle();}detector=f.detector;}String detected=classify(f);phase=detected.equals("A")?"START / RETURN":detected.equals("B")?"END POSITION":detected.equals("H")?"HOLD":"MOVING";
  if(!valid){if(cycleStart>=0||stage==2){rejectedReps++;event++;lastRep="Attempt not counted · "+feedback;}validSince=-1;resetCycle();phase="CORRECT POSITION";status=visible?"CORRECTION":"OUT OF VIEW";return false;}
  if(validSince<0)validSince=captured;
  if(captured-validSince>=500){observedMs=Math.min(7200000,observedMs+Math.min(MAX_GAP,Math.max(0,captured-Math.max(captured-delta,validSince+500))));acceptedFrames++;if(formScore>=0){holdScoreSum+=formScore;holdScores++;}}
  status=captured-validSince<500?"ACQUIRING":task.repetitions?"MONITORING":"HOLDING";
  if(!task.repetitions)return false;
  if(stage==1&&!detected.equals("A")&&cycleStart<0){resetQualityCycle();cycleStart=captured;}
  if(cycleStart>=0){if(formScore>=0){cycleQuality+=formScore;cycleQualityFrames++;}double value=(task.id.equals("curl")||task.id.equals("raise")||task.id.equals("lateral"))?(primary+secondary)/2:primary;if(Double.isFinite(value)){lowPrimary=Math.min(lowPrimary,value);highPrimary=Math.max(highPrimary,value);}if(Double.isFinite(secondary)){lowSecondary=Math.min(lowSecondary,secondary);highSecondary=Math.max(highSecondary,secondary);}}
  if(stage==1&&detected.equals("T"))excursion=true;
  if(!detected.equals(candidate)){candidate=detected;phaseSince=captured;}
  long dwell=task.id.equals("drink")&&detected.equals("B")?800:80;
  if(captured-phaseSince<dwell)return false;
  if(detected.equals("B")&&stage==1){stage=2;excursion=true;if(cycleStart<0)cycleStart=phaseSince;}
  if(detected.equals("A")){
   if(stage==2){long duration=captured-cycleStart;stage=1;cycleStart=-1;excursion=false;event++;
    if(duration>=500&&duration<=15000){reps=Math.min(200,reps+1);if(!task.objects){lastRepScore=scoreCycle();if(scoredReps<200){repScoreSum+=lastRepScore;scoredReps++;}}status="REP COUNTED";code="rep";lastRep="Rep "+reps+" counted"+(lastRepScore>=0?" · Form "+lastRepScore+"%":"")+" · "+String.format(Locale.ROOT,"%.1f",duration/1000d)+" s";resetQualityCycle();feedback=lastRep;return true;}
    rejectedReps++;code=duration<500?"slow":"reset";lastRep="Attempt not counted · "+(duration<500?"movement too fast":"cycle interrupted");feedback=lastRep;status="REP NOT COUNTED";
   }else if(stage==1&&excursion){rejectedReps++;event++;lastRep="Attempt not counted · end position not reached";feedback=lastRep;code="range";status="REP NOT COUNTED";excursion=false;cycleStart=-1;}
   stage=1;
  }
  if(cycleStart>=0&&captured-cycleStart>15000){resetCycle();feedback="Cycle timed out. Return to the start position.";code="reset";event++;}
  return false;
 }
 public int averageFormScore(){return task.objects?-1:task.repetitions?(scoredReps==0?-1:(int)Math.round(repScoreSum/scoredReps)):(holdScores==0?-1:(int)Math.round(holdScoreSum/holdScores));}
 int scoreCycle(){double range=100;if(Double.isFinite(lowPrimary)&&Double.isFinite(highPrimary))switch(task.id){case "squat":range-=Math.max(0,lowPrimary-112)*1.4+Math.max(0,155-highPrimary)*.6;break;case "lunge":range-=Math.max(0,lowPrimary-110)*1.4+Math.max(0,150-highPrimary)*.6;break;case "pushup":case "kneepushup":range-=Math.max(0,lowSecondary-100)*1.5+Math.max(0,155-highSecondary);break;case "curl":range-=Math.max(0,lowPrimary-70)*1.2+Math.max(0,145-highPrimary)*.7;break;case "raise":range-=Math.max(0,160-highPrimary)*.8+Math.max(0,lowPrimary-40)*.5;break;case "lateral":range-=Math.abs(90-highPrimary)*.8+Math.max(0,lowPrimary-25)*.5;break;case "bridge":range-=Math.max(0,155-highPrimary)+Math.max(0,lowPrimary-135);break;}
  double alignment=cycleQualityFrames==0?100:cycleQuality/cycleQualityFrames;return (int)Math.round(Math.max(20,Math.min(100,(Math.max(20,range)+alignment)/2)));}
 void advise(String issue,String text,double penalty,int...joints){framePenalty+=Math.max(0,Math.min(60,penalty));if(formIssue.isEmpty()){formIssue=issue;feedback=text;faultJoints=joints;}}
 String good(String phase,String text){valid=true;code=formIssue.isEmpty()?"tracking":formIssue;if(formIssue.isEmpty())feedback=text;formScore=task.objects?-1:(int)Math.round(Math.max(20,100-Math.min(80,framePenalty)));return phase;}
 String bad(String code,String text,int... joints){this.code=code;feedback=text;faultJoints=joints;valid=false;return "";}
 String degrees(String name,double value){return name+" "+Math.round(value)+"°";}
 String classify(Frame f){
  if(f==null||f.points==null||f.points.length!=17||!Float.isFinite(f.aspect)||f.aspect<.1||f.aspect>10)return bad("frame","Waiting for a valid body detection.");
  float[][] p=f.points;String id=task.id;float a=f.aspect;for(float[] q:p)if(q==null||q.length<3)return bad("frame","Incomplete landmark data.");
  boolean oneSide=id.equals("pushup")||id.equals("kneepushup")||id.equals("plank")||id.equals("bridge")||id.equals("squat")||id.equals("wallsit");
  int tracked=evidenceSide(p,id);if(oneSide){if(!has(p,5+tracked,11+tracked))return bad("frame","Show your shoulder and hip from the side. Tracking paused.",5+tracked,11+tracked);}else if(!has(p,5,6,11,12))return bad("frame","Show both shoulders and hips. Tracking paused.",5,6,11,12);
  visible=true;float torso=oneSide?dist(p,5+tracked,11+tracked,a):(dist(p,5,11,a)+dist(p,6,12,a))*.5f;
  if(torso<.12f)return bad("closer","Move closer; your torso is too small to measure.");
  float sy=oneSide?p[5+tracked][0]:(p[5][0]+p[6][0])*.5f,hy=oneSide?p[11+tracked][0]:(p[11][0]+p[12][0])*.5f;
  if(id.equals("book")){boolean book=false;for(ObjectBox o:f.objects)if(o.label.equals("book")&&o.score>=.55f&&o.right-o.left>.05f&&o.bottom-o.top>.05f)book=true;metrics=book?"Book detected + upper body":"Book not detected";if(!book||!has(p,0)||sy>=hy)return bad("book","Show a book and your upright upper body together.");return good("H","Book and person visible. Reading is not verified.");}
  if(id.equals("drink")){if(!has(p,0)||(!has(p,9)&&!has(p,10)))return bad("hands","Show your face and a hand.",0,9,10);float nearest=100,hand=100;for(ObjectBox o:f.objects)if((o.label.equals("cup")||o.label.equals("bottle"))&&o.score>=.5f)nearest=Math.min(nearest,(float)Math.hypot(((o.left+o.right)*.5f-p[0][1])*a,(o.top+o.bottom)*.5f-p[0][0]));if(nearest==100)return bad("drink","Cup or bottle not confidently detected.");if(has(p,9))hand=Math.min(hand,dist(p,0,9,a));if(has(p,10))hand=Math.min(hand,dist(p,0,10,a));boolean near=nearest<torso*.8f&&hand<torso*.8f,away=nearest>torso*1.05f&&hand>torso*.9f;metrics="Container / torso "+String.format(Locale.ROOT,"%.2f",nearest/torso);return good(near?"B":away?"A":"T",near?"Container near face. Lower it to finish the gesture.":away?"Container away from face. Ready.":"Container moving. Volume is not measured.");}
  if(id.equals("curl")||id.equals("raise")||id.equals("lateral")){
   if(Math.abs((p[5][1]-p[6][1])*a)<torso*.35f)return bad("front","Face the camera for bilateral arm measurements.",5,6);
   if(!has(p,7,8,9,10))return bad("hands","Keep both elbows and wrists visible.",7,8,9,10);
   if(sy>=hy-.05f)return bad("upright","Stand or sit upright facing the camera.",5,6,11,12);
   if(id.equals("curl")){
    double l=angle(p,5,7,9,a),r=angle(p,6,8,10,a);if(!Double.isFinite(l)||!Double.isFinite(r))return bad("hands","Separate your wrists and elbows in the camera view.");primary=l;secondary=r;metrics=degrees("L elbow",l)+" · "+degrees("R",r)+" · 70° bent / 145° extended";
    if(p[7][0]<p[5][0]+.04f||p[8][0]<p[6][0]+.04f)advise("elbows","Rep tracking continues. Try keeping upper arms steadier.",20,7,8);
    if(Math.abs(l-r)>38)advise("symmetry","Tracking both arms. Aim for a more even movement.",Math.abs(l-r)*.55,7,8,9,10);
    return good((l+r)/2<95&&Math.max(l,r)<130?"B":l>135&&r>135?"A":"T",l<70&&r<70?"Curl endpoint detected. Extend both elbows.":l>145&&r>145?"Arms extended. Ready to curl.":"Elbows bending: "+Math.round((l+r)/2)+"°");
   }
   double l=angle(p,11,5,7,a),r=angle(p,12,6,8,a);if(!Double.isFinite(l)||!Double.isFinite(r))return bad("hands","Separate your elbows and shoulders in the camera view.");primary=l;secondary=r;metrics=degrees("L arm lift",l)+" · "+degrees("R",r);
   if(Math.abs(l-r)>38)advise("symmetry","Rep tracking continues. Aim to raise both sides together.",Math.abs(l-r)*.55,7,8,9,10);
   if(id.equals("lateral")){
    if(angle(p,5,7,9,a)<125||angle(p,6,8,10,a)<125)advise("extend","Arm lift is tracked. Try a steadier gentle elbow bend.",20,7,8);
    return good(l>60&&r>60&&l<145&&r<145?"B":l<35&&r<35?"A":"T",l>75&&r>75?"Shoulder-height endpoint reached. Lower both arms.":l<25&&r<25?"Arms by your sides. Ready.":"Arm lift measured at "+Math.round((l+r)/2)+"°");
   }
   float head=has(p,0)?p[0][0]:sy-.1f;boolean up=(p[9][0]<head&&p[10][0]<head)||((l+r)/2>115&&Math.min(l,r)>90&&p[9][0]<sy-.03f&&p[10][0]<sy-.03f),down=p[9][0]>sy+.04f&&p[10][0]>sy+.04f&&(l+r)/2<70;
   return good(up?"B":down?"A":"T",up?"Both hands overhead. Lower them to finish.":down?"Hands below shoulders. Ready.":"Hands rising. Use a comfortable lift, then return both arms.");
  }
  if(id.equals("pushup")||id.equals("kneepushup")||id.equals("plank")||id.equals("sideplank")||id.equals("bridge")){
   int side=evidenceSide(p,id),sh=5+side,el=7+side,wr=9+side,hp=11+side,kn=13+side,an=id.equals("kneepushup")?kn:15+side;
   if(id.equals("bridge")?!has(p,sh,hp,kn,15+side):!has(p,sh,el,wr,hp,an))return bad("side","Use a side view; show shoulder, elbow, wrist, hip and "+(id.equals("kneepushup")?"knee.":"ankle."),sh,el,wr,hp,an);
   boolean horizontal=Math.abs((p[sh][1]-p[an][1])*a)>Math.abs(p[sh][0]-p[an][0])*.85f;
   double line=angle(p,sh,hp,an,a),arm=angle(p,sh,el,wr,a);primary=line;secondary=arm;metrics=degrees("Body line",line)+" · "+degrees("Elbow",arm);
   if(!id.equals("bridge")&&(!Double.isFinite(line)||!Double.isFinite(arm)))return bad("side","Arm or body landmarks overlap. Reframe from the side.");
   if(id.equals("bridge")){
    if(!has(p,kn,15+side))return bad("feet","Show hip, knee and ankle from the side.",hp,kn,15+side);
    double hip=angle(p,sh,hp,kn,a),knee=angle(p,hp,kn,15+side,a);if(!Double.isFinite(hip)||!Double.isFinite(knee))return bad("side","Leg landmarks overlap. Use a clear side view.");primary=hip;secondary=knee;metrics=degrees("Hip",hip)+" · "+degrees("Knee",knee)+" · hip 155° up / 135° down";
    if(p[sh][0]<p[hp][0]-.18f||knee>165||knee<30)return bad("bridge","Lie on your back with bent knees and feet visible.",sh,hp,kn,15+side);
    if(knee>135||knee<45)advise("bridge","Bridge motion is tracked. Adjust support only within a comfortable range.",20,hp,kn);return good(hip>145?"B":hip<130?"A":"T",hip>155?"Hip extension endpoint reached. Lower under control.":hip<135?"Hips lowered. Ready for bridge.":"Hip extension measured at "+Math.round(hip)+"°");
   }
   if(id.equals("sideplank")&&(Math.abs(p[5][0]-p[6][0])<torso*.18f||Math.abs((p[5][1]-p[6][1])*a)>torso*.75f))return bad("stack","Stack your shoulders vertically in a side plank.",5,6);
   if(!horizontal)return bad("side","Move the camera to the side at body height.",sh,hp,an);
   float expectedY=p[sh][0]+(p[an][0]-p[sh][0])*(p[hp][1]-p[sh][1])/(p[an][1]-p[sh][1]);
   if(line<110)return bad("side","Body shape is not clear enough to track this exercise. Reframe the side view.",sh,hp,an);if(line<165)advise(p[hp][0]>expectedY?"hips_up":"hips_down",p[hp][0]>expectedY?"Movement is tracked. Try gently lifting hips toward your body line.":"Movement is tracked. Try gently aligning hips with your body line.",(165-line)*.8,sh,hp,an);
   if(p[hp][0]>=p[el][0]+.12f)return bad("elevate","Show your raised body and visible support. Tracking paused.",el,hp);if(p[hp][0]>=p[el][0]-.015f)advise("elevate","Movement is tracked. Keep your support stable.",15,el,hp);
   if(id.equals("plank")||id.equals("sideplank"))return good("H","Body line "+Math.round(line)+"°. Hold time advancing.");
   return good(arm<120?"B":arm>145?"A":"T",arm<105?"Lower endpoint reached. Press back up.":arm>155?"Arms extended. Ready to lower.":"Elbow bend measured at "+Math.round(arm)+"°");
  }
  if(oneSide){tracked=lowerSide(p);if(!has(p,11+tracked,13+tracked,15+tracked))return bad("feet","Show your hip, knee and ankle clearly on one side.",11+tracked,13+tracked,15+tracked);}else if(!has(p,13,14,15,16))return bad("feet","Step back until knees and ankles are visible.",13,14,15,16);
  if(sy>=hy-.04f)return bad("upright","Show an upright torso and your whole body.",5,6,11,12);
  double left=angle(p,11,13,15,a),right=angle(p,12,14,16,a);primary=left;secondary=right;metrics=degrees("L knee",left)+" · "+degrees("R",right);
  if(id.equals("squat")||id.equals("wallsit")){
   // Best visible side avoids requiring two independent side-on knee angles.
   int s=lowerSide(p);double knee=s==0?left:right;if(!Double.isFinite(knee))return bad("frame","Leg landmarks overlap. Change your camera angle.",11+s,13+s,15+s);primary=knee;metrics=degrees("Tracked knee",knee)+(id.equals("squat")?" · 112° bent / 155° standing":" · hold window 75–115°");
   if(id.equals("wallsit")){if(knee<55||knee>145)return bad("holdrange","Show a recognizable bent-knee hold. Use a comfortable range.",13+s);if(knee<75||knee>115)advise("holdrange","Hold time is advancing. The guide shows a different bend; stay comfortable.",Math.abs(knee-95)*.7,13+s);return good("H","Knee bend in hold window. Time advancing; wall contact unverified.");}
   return good(knee<135?"B":knee>150?"A":"T",knee<112?"Squat endpoint detected. Return to standing.":knee>155?"Standing endpoint detected. Ready.":"Knee bend "+Math.round(knee)+"°. Keep your movement comfortable.");
  }
  if(id.equals("lunge")){
   if(Math.abs(p[15][1]-p[16][1])*a<torso*.22f)return bad("split","Use a side view with feet in a clear split stance.",15,16);
   double knee=Math.min(left,right);primary=knee;metrics=degrees("Bent knee",knee)+" · 110° bent / both 150° standing";
   return good(knee<130?"B":left>140&&right>140?"A":"T",knee<110?"Lunge endpoint detected. Return to standing.":left>150&&right>150?"Both legs extended. Ready.":"Lunge knee bend "+Math.round(knee)+"°");
  }
  if(id.equals("jack")){
   if(!has(p,9,10))return bad("hands","Keep both wrists and ankles in view.",9,10);
   float shoulders=Math.abs(p[5][1]-p[6][1])*a,feet=Math.abs(p[15][1]-p[16][1])*a;
   if(shoulders<torso*.35f)return bad("front","Face the camera so both shoulders are separated.",5,6);
   boolean wide=feet>shoulders*1.3f,closed=feet<shoulders*1.1f,up=p[9][0]<sy+.02f&&p[10][0]<sy+.02f,down=p[9][0]>sy+.15f&&p[10][0]>sy+.15f;
   metrics="Feet / shoulders "+String.format(Locale.ROOT,"%.2f",feet/shoulders)+" · arms "+(up?"up":down?"down":"moving");
   return good(wide&&up?"B":closed&&down?"A":"T",wide&&!up?"Feet open; both hands still need to rise above shoulders.":up&&!wide?"Hands up; feet have not reached the open position.":closed&&down?"Closed endpoint detected. Ready.":wide&&up?"Open endpoint detected. Close arms and legs together.":"Arms and feet moving between endpoints.");
  }
  return bad("unsupported","This activity has no local camera verifier.");
 }
 static int evidenceSide(float[][] p,String kind){
  int[] ids=kind.equals("bridge")?new int[]{5,11,13,15}:kind.equals("kneepushup")?new int[]{5,7,9,11,13}:kind.equals("squat")||kind.equals("wallsit")?new int[]{5,11,13,15}:new int[]{5,7,9,11,15};
  float l=0,r=0;boolean a=true,b=true;for(int i:ids){a&=has(p,i);b&=has(p,i+1);l+=p[i][2];r+=p[i+1][2];}
  if(kind.equals("sideplank")){a&=p[7][0]>p[11][0];b&=p[8][0]>p[12][0];}
  if(a!=b)return a?0:1;return r>l?1:0;
 }
 static int lowerSide(float[][] p){boolean lGood=has(p,11,13,15),rGood=has(p,12,14,16);if(lGood!=rGood)return lGood?0:1;return p[11][2]+p[13][2]+p[15][2]>=p[12][2]+p[14][2]+p[16][2]?0:1;}
 static int side(float[][] p){boolean lGood=has(p,5,7,9,11,15),rGood=has(p,6,8,10,12,16);if(lGood!=rGood)return lGood?0:1;float l=0,r=0;for(int i:new int[]{5,7,9,11,15}){l+=p[i][2];r+=p[i+1][2];}return r>l?1:0;}
 static boolean has(float[][] p,int... ids){for(int i:ids){if(p[i]==null||p[i].length<3||!Float.isFinite(p[i][0])||!Float.isFinite(p[i][1])||!Float.isFinite(p[i][2])||p[i][2]<.4f||p[i][0]<0||p[i][0]>1||p[i][1]<0||p[i][1]>1)return false;}return true;}
 static float dist(float[][] p,int a,int b,float aspect){return(float)Math.hypot((p[a][1]-p[b][1])*aspect,p[a][0]-p[b][0]);}
 static double angle(float[][] p,int a,int b,int c,float aspect){double x=(p[a][1]-p[b][1])*aspect,y=p[a][0]-p[b][0],u=(p[c][1]-p[b][1])*aspect,v=p[c][0]-p[b][0],den=Math.hypot(x,y)*Math.hypot(u,v);if(den<1e-7)return Double.NaN;return Math.toDegrees(Math.acos(Math.max(-1,Math.min(1,(x*u+y*v)/den))));}
}
