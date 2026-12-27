import app.awaken.rpg.*;import java.util.*;
/** Geometric and cue-policy fixtures test explicit boundaries; they are not a population accuracy study. */
public class MotionFeedbackTest {
 static int checks;static void ok(boolean v,String s){if(!v)throw new AssertionError(s);checks++;}
 static void point(float[][] p,int i,float y,float x){LocalMotionTest.point(p,i,y,x);}
 static LocalMotion.Frame pose(String kind,boolean b){
  if(kind.equals("wallsit"))return LocalMotionTest.pose("squat",true);
  if(kind.equals("kneepushup")){LocalMotion.Frame f=LocalMotionTest.pose("pushup",b);for(int side=0;side<2;side++)point(f.points,13+side,f.points[15+side][0],f.points[15+side][1]);return f;}
  float[][] p=LocalMotionTest.body();
  if(kind.equals("lateral")&&b){for(int s=0;s<2;s++){point(p,7+s,.35f,s==0?.15f:.85f);point(p,9+s,.35f,s==0?.01f:.99f);}}
  if(kind.equals("lunge")){for(int s=0;s<2;s++){point(p,11+s,.6f,s==0?.4f:.6f);point(p,13+s,.775f,s==0?.3f:.7f);point(p,15+s,.95f,s==0?.2f:.8f);}if(b){point(p,11,.6f,.25f);point(p,13,.65f,.5f);point(p,15,.95f,.5f);}}
  if(kind.equals("bridge")){for(int s=0;s<2;s++){float x=s*.02f;point(p,5+s,.72f,.15f+x);point(p,7+s,.8f,.15f+x);point(p,9+s,.85f,.25f+x);point(p,11+s,b?.58f:.78f,(b?.4f:.42f)+x);point(p,13+s,.5f,.65f+x);point(p,15+s,.8f,.8f+x);}}
  if(kind.equals("sideplank")){for(int s=0;s<2;s++){float y=-s*.25f;point(p,5+s,.45f+y,.2f);point(p,7+s,.65f+y,.2f);point(p,9+s,.75f+y,.2f);point(p,11+s,.46f+y,.5f);point(p,15+s,.48f+y,.8f);}}
  return new LocalMotion.Frame(p,.75f,Collections.emptyList());
 }
 static void feed(LocalMotion m,LocalMotion.Frame f,long a,long b){LocalMotionTest.feed(m,f,a,b);}
 public static void main(String[] args){
  for(String kind:new String[]{"kneepushup","lateral","lunge","bridge"}){LocalMotion m=new LocalMotion(kind,10,1);feed(m,pose(kind,false),0,500);ok(m.valid,"start "+kind+" "+m.feedback);feed(m,pose(kind,true),700,2000);ok(m.valid,"end "+kind+" "+m.feedback);feed(m,pose(kind,false),2200,13000);ok(m.reps==1&&m.complete(),"cycle "+kind+" "+m.metrics);LocalMotion still=new LocalMotion(kind,10,1);feed(still,pose(kind,true),0,15000);ok(!still.complete(),"static end cannot complete "+kind);}
  for(String kind:new String[]{"wallsit","sideplank"}){LocalMotion m=new LocalMotion(kind,10,0);feed(m,pose(kind,false),0,12000);ok(m.complete(),"measured hold "+kind+" "+m.feedback);}
  LocalMotion m=new LocalMotion("pushup",10,1);LocalMotion.Frame good=LocalMotionTest.pose("pushup",false);good.points[6][2]=.1f;good.points[12][2]=.1f;feed(m,good,0,1000);ok(m.valid,"hidden far side does not prevent visible-side tracking");
  LocalMotion.Frame bad=LocalMotionTest.pose("pushup",false);point(bad.points,11,.7f,.5f);point(bad.points,12,.7f,.54f);feed(m,bad,1100,1800);ok(!m.valid&&m.code.equals("side")&&m.faultJoints.length==3,"gross body-shape departure pauses tracking");ok(m.reps==0,"fault does not invent reps");
  bad=LocalMotionTest.pose("pushup",false);point(bad.points,11,.1f,.5f);point(bad.points,12,.1f,.54f);m.observe(1900,1910,bad);ok(!m.valid&&m.code.equals("side"),"gross pike pauses tracking rather than fabricating form");
  LocalMotion arms=new LocalMotion("curl",10,1);bad=LocalMotionTest.pose("curl",true);point(bad.points,10,.8f,.65f);arms.observe(0,10,bad);ok(arms.valid&&arms.formScore<100&&arms.code.equals("symmetry"),"asymmetric arms receive measured feedback without blocking tracking");ok(arms.metrics.contains("°"),"actual angle evidence exposed");
  LocalMotion shortRep=new LocalMotion("squat",10,1);feed(shortRep,LocalMotionTest.pose("squat",false),0,500);LocalMotion.Frame half=LocalMotionTest.pose("squat",false);point(half.points,13,.76f,.46f);point(half.points,14,.76f,.66f);feed(shortRep,half,600,1000);feed(shortRep,LocalMotionTest.pose("squat",false),1100,1400);ok(shortRep.reps==0&&shortRep.rejectedReps==1,"partial range reported without count");
  LocalMotion invalid=new LocalMotion("plank",10,0);bad=LocalMotionTest.pose("plank",false);for(int i:new int[]{7,9})point(bad.points,i,bad.points[5][0],bad.points[5][1]);for(int i:new int[]{8,10})point(bad.points,i,bad.points[6][0],bad.points[6][1]);feed(invalid,bad,0,12000);ok(!invalid.complete(),"overlapping arm joints cannot hold-credit");
  bad=LocalMotionTest.pose("raise",false);bad.points[7]=null;invalid.observe(12100,12110,bad);ok(!invalid.valid,"malformed landmark rejected without crash");
  LocalMotion fast=new LocalMotion("raise",10,1);feed(fast,LocalMotionTest.pose("raise",false),0,200);feed(fast,LocalMotionTest.pose("raise",true),300,400);feed(fast,LocalMotionTest.pose("raise",false),500,600);ok(fast.reps==0&&fast.rejectedReps==1&&fast.code.equals("slow"),"measured brief cycle rejected");
  LocalMotion aborted=new LocalMotion("raise",10,1);feed(aborted,LocalMotionTest.pose("raise",false),0,500);feed(aborted,LocalMotionTest.pose("raise",true),600,1000);LocalMotion.Frame lost=LocalMotionTest.pose("raise",true);lost.points[5][2]=0;aborted.observe(1100,1110,lost);ok(aborted.reps==0&&aborted.rejectedReps==1&&aborted.lastRep.contains("not counted"),"lost tracking leaves a persistent attempt reason");
  CoachPolicy policy=new CoachPolicy();LocalMotion observed=new LocalMotion("curl",10,1);observed.valid=false;observed.code="symmetry";int cues=0;for(long t=0;t<=10000;t+=100)if(!policy.update(t,t+10,observed).isEmpty())cues++;ok(cues==1,"persistent fault sounds once, not on a timer");
  observed.valid=true;observed.code="tracking";cues=0;for(long t=10100;t<=13000;t+=100)if(policy.update(t,t+10,observed).equals("corrected"))cues++;ok(cues==1,"sustained measured recovery sounds once");
  observed.valid=false;observed.code="symmetry";cues=0;for(long t=13100;t<=16000;t+=100)if(policy.update(t,t+10,observed).equals("symmetry"))cues++;ok(cues==1,"resolved fault can trigger on a new episode");
  policy.reset();cues=0;for(long t=0;t<=10000;t+=100){observed.code=t%200==0?"frame":"hands";if(!policy.update(t,t+10,observed).isEmpty())cues++;}ok(cues==0,"brief detection flicker causes no speech");
  policy.reset();observed.code="frame";for(long t=0;t<1000;t+=100)ok(policy.update(t,t+2000,observed).isEmpty(),"stale evidence cannot trigger voice");
  System.out.println("PASS "+checks+" measured-feedback / new-mode assertions");
 }
}
