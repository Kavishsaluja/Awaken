package app.awaken.rpg;
/** Deterministic capture/session checks, not semantic task recognition or anti-spoofing. */
public final class EvidencePolicy {
 public static boolean eligible(String startedDay,String today,long activeMs,int requiredSeconds,int expected,int current,int target,boolean scheduled){return startedDay!=null&&startedDay.equals(today)&&requiredSeconds>=10&&requiredSeconds<=7200&&activeMs>=requiredSeconds*1000L&&activeMs<=7300_000L&&expected==current&&current>=0&&current<target&&scheduled;}
 public static long observedDelta(long elapsed){return elapsed>=0&&elapsed<=2000?elapsed:0;}
 public static boolean visibleImage(double mean,double variance){return Double.isFinite(mean)&&Double.isFinite(variance)&&mean>=8&&mean<=247&&variance>=20;}
 public static int suggestedSeconds(String title){java.util.regex.Matcher m=java.util.regex.Pattern.compile("(?i)(\\d{1,3})\\s*(?:minutes?|mins?)\\b").matcher(title);if(m.find())return Math.max(10,Math.min(7200,Integer.parseInt(m.group(1))*60));return 30;}
}
