package app.awaken.rpg;
/** Evidence-driven voice events. Time alone never causes a cue or repetition. */
public final class CoachPolicy {
 java.util.Set<String> spoken=new java.util.HashSet<>();String candidate="";int lastEvent;long since=-1,last=-1,goodSince=-1;int samples;boolean hadFault;
 public void reset(){candidate="";spoken.clear();lastEvent=0;since=last=goodSince=-1;samples=0;hadFault=false;}
 public String update(long captured,long now,LocalMotion m){
  if(captured<=last||now<captured||now-captured>LocalMotion.MAX_RESULT_AGE)return "";
  if(last>=0&&captured-last>LocalMotion.MAX_GAP){candidate="";since=-1;samples=0;goodSince=-1;}
  last=captured;String code=m.formIssue.isEmpty()?m.code:m.formIssue;
  if(m.event!=lastEvent){lastEvent=m.event;if(m.formIssue.isEmpty()&&(code.equals("range")||code.equals("slow")||code.equals("reset")))return code;}
  if(m.valid&&m.formIssue.isEmpty()&&(code.equals("tracking")||code.equals("rep"))){
   candidate="";samples=0;since=-1;if(goodSince<0)goodSince=captured;
   if(hadFault&&captured-goodSince>=1200){hadFault=false;spoken.clear();return "corrected";}return "";
  }
  goodSince=-1;
  if(!code.equals(candidate)){candidate=code;since=captured;samples=0;}samples++;
  if(samples<3||captured-since<450||spoken.contains(code))return "";
  spoken.add(code);hadFault=true;return code;
 }
}
