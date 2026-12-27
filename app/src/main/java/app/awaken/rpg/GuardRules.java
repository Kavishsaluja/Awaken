package app.awaken.rpg;
/** Pure rule used by both launcher and accessibility gate. No rule can silently enable the gate. */
public final class GuardRules {
 public static boolean blocked(boolean enabled,boolean protectedApp,boolean questExists,boolean scheduled,int value,int target,long releaseUntil,long now){return enabled&&!protectedApp&&questExists&&scheduled&&target>0&&value<target&&now>=releaseUntil;}
 public static boolean mayConfigure(boolean protectedApp,long questId){return !protectedApp&&questId>0;}
}
