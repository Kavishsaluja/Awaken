"""Development transformation retained with the source for review; run once against the 8.0 tree only."""
from pathlib import Path
p=Path('app/src/main/java/app/awaken/rpg/LocalMotion.java');s=p.read_text()
def rep(a,b):
 global s
 if a not in s:raise Exception('Missing '+a[:90])
 s=s.replace(a,b)
rep('motion-rules-v2','motion-rules-v3-accessible')
rep('requiredSeconds,requiredReps,reps,frames;','requiredSeconds,requiredReps,reps,frames,formScore,scoredReps;')
rep('complete=m.complete();','complete=m.complete();formScore=m.averageFormScore();scoredReps=m.scoredReps;')
rep(' public boolean visible,valid;',' public int formScore=-1,lastRepScore=-1,scoredReps;public String formIssue="";double framePenalty,repScoreSum,holdScoreSum,cycleQuality;int holdScores,cycleQualityFrames;double lowPrimary=Double.POSITIVE_INFINITY,highPrimary=Double.NEGATIVE_INFINITY,lowSecondary=Double.POSITIVE_INFINITY,highSecondary=Double.NEGATIVE_INFINITY;\n public boolean visible,valid;')
rep('void resetCycle(){phaseSince=', 'void resetQualityCycle(){cycleQuality=0;cycleQualityFrames=0;lowPrimary=lowSecondary=Double.POSITIVE_INFINITY;highPrimary=highSecondary=Double.NEGATIVE_INFINITY;}\n void resetCycle(){resetQualityCycle();phaseSince=')
rep('valid=false;visible=false;status="PAUSED"','valid=false;visible=false;formScore=-1;formIssue="";status="PAUSED"')
rep('primary=secondary=Double.NaN;faultJoints=new int[0];metrics=', 'primary=secondary=Double.NaN;formIssue="";framePenalty=0;formScore=-1;faultJoints=new int[0];metrics=')
rep('acceptedFrames++;}', 'acceptedFrames++;if(formScore>=0){holdScoreSum+=formScore;holdScores++;}}')
rep('if(stage==1&&!detected.equals("A")&&cycleStart<0)cycleStart=captured;', 'if(stage==1&&!detected.equals("A")&&cycleStart<0){resetQualityCycle();cycleStart=captured;}\n  if(cycleStart>=0){if(formScore>=0){cycleQuality+=formScore;cycleQualityFrames++;}double value=(task.id.equals("curl")||task.id.equals("raise")||task.id.equals("lateral"))?(primary+secondary)/2:primary;if(Double.isFinite(value)){lowPrimary=Math.min(lowPrimary,value);highPrimary=Math.max(highPrimary,value);}if(Double.isFinite(secondary)){lowSecondary=Math.min(lowSecondary,secondary);highSecondary=Math.max(highSecondary,secondary);}}')
rep('reps=Math.min(200,reps+1);status="REP ACCEPTED";code="rep";lastRep="Rep "+reps+" · "+String.format(Locale.ROOT,"%.1f",duration/1000d)+" s · endpoints reached";', 'reps=Math.min(200,reps+1);if(!task.objects){lastRepScore=scoreCycle();repScoreSum+=lastRepScore;scoredReps++;}status="REP COUNTED";code="rep";lastRep="Rep "+reps+" counted"+(lastRepScore>=0?" · Form "+lastRepScore+"%":"")+" · "+String.format(Locale.ROOT,"%.1f",duration/1000d)+" s";resetQualityCycle();')
rep('String good(String phase,String text){valid=true;code="tracking";feedback=text;return phase;}','''public int averageFormScore(){return task.objects?-1:task.repetitions?(scoredReps==0?-1:(int)Math.round(repScoreSum/scoredReps)):(holdScores==0?-1:(int)Math.round(holdScoreSum/holdScores));}
 int scoreCycle(){double range=100;if(Double.isFinite(lowPrimary)&&Double.isFinite(highPrimary))switch(task.id){case "squat":range-=Math.max(0,lowPrimary-112)*1.4+Math.max(0,155-highPrimary)*.6;break;case "lunge":range-=Math.max(0,lowPrimary-110)*1.4+Math.max(0,150-highPrimary)*.6;break;case "pushup":case "kneepushup":range-=Math.max(0,lowSecondary-100)*1.5+Math.max(0,155-highSecondary);break;case "curl":range-=Math.max(0,lowPrimary-70)*1.2+Math.max(0,145-highPrimary)*.7;break;case "raise":range-=Math.max(0,160-highPrimary)*.8+Math.max(0,lowPrimary-40)*.5;break;case "lateral":range-=Math.abs(90-highPrimary)*.8+Math.max(0,lowPrimary-25)*.5;break;case "bridge":range-=Math.max(0,155-highPrimary)+Math.max(0,lowPrimary-135);break;}
  double alignment=cycleQualityFrames==0?100:cycleQuality/cycleQualityFrames;return (int)Math.round(Math.max(20,Math.min(100,(Math.max(20,range)+alignment)/2)));}
 void advise(String issue,String text,double penalty,int...joints){framePenalty+=Math.max(0,Math.min(60,penalty));if(formIssue.isEmpty()){formIssue=issue;feedback=text;faultJoints=joints;}}
 String good(String phase,String text){valid=true;code=formIssue.isEmpty()?"tracking":formIssue;if(formIssue.isEmpty())feedback=text;formScore=task.objects?-1:(int)Math.round(Math.max(20,100-Math.min(80,framePenalty)));return phase;}''')
# Form faults become measured coaching deductions rather than invalid observations.
rep('return bad("elbows","Elbows have lifted. Lower your upper arms.",7,8);','advise("elbows","Rep tracking continues. Try keeping upper arms steadier.",20,7,8);')
rep('return bad("symmetry","Arms differ by "+Math.round(Math.abs(l-r))+"°. Move them together.",7,8,9,10);','advise("symmetry","Tracking both arms. Aim for a more even movement.",Math.abs(l-r)*.55,7,8,9,10);')
rep('l<70&&r<70?"B":l>145&&r>145?"A":"T"','(l+r)/2<95&&Math.max(l,r)<130?"B":l>135&&r>135?"A":"T"')
rep('return bad("symmetry","Arms at different heights. Match both sides.",7,8,9,10);','advise("symmetry","Rep tracking continues. Aim to raise both sides together.",Math.abs(l-r)*.55,7,8,9,10);')
rep('return bad("extend","Keep a gentle elbow bend, with arms mostly extended.",7,8);','advise("extend","Arm lift is tracked. Try a steadier gentle elbow bend.",20,7,8);')
rep('l>75&&r>75&&l<120&&r<120?"B":l<25&&r<25?"A":"T"','l>60&&r>60&&l<145&&r<145?"B":l<35&&r<35?"A":"T"')
rep('boolean up=p[9][0]<head&&p[10][0]<head,down=p[9][0]>sy+.05f&&p[10][0]>sy+.05f;','boolean up=(l+r)/2>115&&Math.min(l,r)>90&&p[9][0]<sy-.03f&&p[10][0]<sy-.03f,down=p[9][0]>sy+.04f&&p[10][0]>sy+.04f&&(l+r)/2<70;')
rep('Both must reach overhead.','Use a comfortable lift, then return both arms.')
rep('Math.abs(p[sh][0]-p[an][0])*1.2f','Math.abs(p[sh][0]-p[an][0])*.85f')
rep('p[sh][0]<p[hp][0]-.06f||knee>135||knee<45','p[sh][0]<p[hp][0]-.18f||knee>165||knee<30')
rep('return good(hip>155?"B":hip<135?"A":"T",','if(knee>135||knee<45)advise("bridge","Bridge motion is tracked. Adjust support only within a comfortable range.",20,hp,kn);return good(hip>145?"B":hip<130?"A":"T",')
rep('Math.abs(p[5][0]-p[6][0])<torso*.3f||Math.abs((p[5][1]-p[6][1])*a)>torso*.5f','Math.abs(p[5][0]-p[6][0])<torso*.18f||Math.abs((p[5][1]-p[6][1])*a)>torso*.75f')
rep('if(line<145)return bad(p[hp][0]>expectedY?"hips_up":"hips_down",p[hp][0]>expectedY?"Hips appear below the shoulder–ankle line. Lift them slightly.":"Hips appear above the body line. Lower them slightly.",sh,hp,an);','if(line<110)return bad("side","Body shape is not clear enough to track this exercise. Reframe the side view.",sh,hp,an);if(line<165)advise(p[hp][0]>expectedY?"hips_up":"hips_down",p[hp][0]>expectedY?"Movement is tracked. Try gently lifting hips toward your body line.":"Movement is tracked. Try gently aligning hips with your body line.",(165-line)*.8,sh,hp,an);')
rep('if(p[hp][0]>=p[el][0]-.015f)return bad("elevate","Raise your body off the floor; keep your support visible.",el,hp);','if(p[hp][0]>=p[el][0]+.12f)return bad("elevate","Show your raised body and visible support. Tracking paused.",el,hp);if(p[hp][0]>=p[el][0]-.015f)advise("elevate","Movement is tracked. Keep your support stable.",15,el,hp);')
rep('arm<105?"B":arm>155?"A":"T"','arm<120?"B":arm>145?"A":"T"')
rep('if(knee<75||knee>115)return bad("holdrange","Adjust knee bend into the displayed hold window. Wall contact is not measured.",13+s);return good','if(knee<55||knee>145)return bad("holdrange","Show a recognizable bent-knee hold. Use a comfortable range.",13+s);if(knee<75||knee>115)advise("holdrange","Hold time is advancing. The guide shows a different bend; stay comfortable.",Math.abs(knee-95)*.7,13+s);return good')
rep('return good(knee<112?"B":knee>155?"A":"T",','return good(knee<135?"B":knee>150?"A":"T",')
rep('Knee bend "+Math.round(knee)+"°. End position not reached yet.','Knee bend "+Math.round(knee)+"°. Keep your movement comfortable.')
rep('torso*.35f)return bad("split"','torso*.22f)return bad("split"')
rep('return good(knee<110?"B":left>150&&right>150?"A":"T",','return good(knee<130?"B":left>140&&right>140?"A":"T",')
rep('feet>shoulders*1.45f,closed=feet<shoulders*1.05f,up=p[9][0]<sy&&p[10][0]<sy,down=p[9][0]>hy-.03f&&p[10][0]>hy-.03f','feet>shoulders*1.3f,closed=feet<shoulders*1.1f,up=p[9][0]<sy+.02f&&p[10][0]<sy+.02f,down=p[9][0]>sy+.15f&&p[10][0]>sy+.15f')
p.write_text(s)
p=Path('app/src/main/java/app/awaken/rpg/CoachPolicy.java');s=p.read_text().replace('String code=m.code;','String code=m.formIssue.isEmpty()?m.code:m.formIssue;').replace('if(code.equals("range")||code.equals("slow")||code.equals("reset"))return code;','if(m.formIssue.isEmpty()&&(code.equals("range")||code.equals("slow")||code.equals("reset")))return code;').replace('if(m.valid&&!(code.equals("range")||code.equals("slow")||code.equals("reset")))','if(m.valid&&m.formIssue.isEmpty()&&(code.equals("tracking")||code.equals("rep")))');p.write_text(s)
