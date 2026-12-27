package app.awaken.rpg;
import java.util.*;
/** Measurable offline objectives. Display names deliberately state the evidence being checked. */
public final class LocalTask {
 public final String id,name,guide;public final boolean repetitions,objects;
 private LocalTask(String id,String name,String guide,boolean reps,boolean objects){this.id=id;this.name=name;this.guide=guide;repetitions=reps;this.objects=objects;}
 public static final LocalTask[] ALL={
 new LocalTask("squat","Squats","Show your entire body from the side or a slight angle. Stand tall, bend your knees, then return to standing.",true,false),
 new LocalTask("pushup","Push-ups","Use a side view with hands, shoulders, hips and feet visible. Begin on hands and knees so tracking can acquire your whole body, then extend your legs. Lower under control, then extend your arms.",true,false),
 new LocalTask("jack","Jumping jacks","Face the camera with your whole body visible. Open feet and raise both arms; close feet and lower arms.",true,false),
 new LocalTask("curl","Arm curls","Keep your shoulders, elbows and wrists visible. Keep upper arms down; bend and extend both elbows. Weight is not measured.",true,false),
 new LocalTask("raise","Overhead raises","Face the camera with hips and hands visible. Raise both hands above your head, then lower them below your shoulders.",true,false),
 new LocalTask("plank","Plank position","Use a side view. Show shoulders, elbows, hips and feet. Hold a straight elevated body line. This is pose feedback, not a clinical form assessment.",false,false),
 new LocalTask("kneepushup","Knee push-ups","Side view. Keep shoulder, hip and supporting knee aligned. Show the full supporting arm. Counts arm-bend cycles, not load or depth in 3D.",true,false),
 new LocalTask("lateral","Lateral arm raises","Face the camera. Raise mostly extended arms from your sides to shoulder height, then lower. Camera measures arm positions; weight is not measured.",true,false),
 new LocalTask("lunge","Split-stance lunges","Side view with both legs visible. Start with both legs extended in a split stance, bend, then return. Tracks knee bend; foot pressure and balance are not measured.",true,false),
 new LocalTask("bridge","Glute bridges","Side view. Lie on your back, knees bent and feet planted. Lift hips until shoulder, hip and knee align, then lower. Do not force your range.",true,false),
 new LocalTask("wallsit","Bent-knee hold","Side view. Hold a comfortable supported squat with measured knee bend in the 75–115 degree window. Wall contact and joint loading are not verified.",false,false),
 new LocalTask("sideplank","Side plank position","Side-on to the camera with shoulders stacked vertically. Show the supporting arm, hips and ankles. Measures visible body alignment only.",false,false),
 new LocalTask("book","Book + person in view","Keep a physical book and your upper body clearly visible. Measures their camera presence only; it cannot prove reading or comprehension.",false,true),
 new LocalTask("drink","Drinking gestures","Show a cup or bottle, your face and a hand. Move it from away to your mouth, hold briefly, then lower it. Measures gestures, not water volume or swallowing.",true,true)};
 public static LocalTask get(String id){for(LocalTask t:ALL)if(t.id.equals(id))return t;return null;}
 public String goalTitle(int seconds,int reps){return repetitions?reps+" "+name.toLowerCase(Locale.ROOT):name+" · "+seconds+" seconds";}
 public static LocalTask suggest(String title){String s=title.toLowerCase(Locale.ROOT);if(s.contains("knee push-up")||s.contains("knee pushup"))return get("kneepushup");if(s.contains("side plank"))return get("sideplank");if(s.contains("lateral arm raise"))return get("lateral");if(s.contains("split-stance lunge"))return get("lunge");if(s.contains("glute bridge"))return get("bridge");if(s.contains("bent-knee hold"))return get("wallsit");if(s.contains("squat"))return get("squat");if(s.contains("push-up")||s.contains("pushup"))return get("pushup");if(s.contains("jumping jack"))return get("jack");if(s.contains("curl"))return get("curl");if(s.contains("overhead raise"))return get("raise");if(s.contains("plank"))return get("plank");if(s.contains("book + person"))return get("book");if(s.contains("drinking gesture"))return get("drink");return null;}
}
