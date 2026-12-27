package app.awaken.rpg;

import android.content.Context;
import org.json.*;
import java.io.*;
import java.util.*;

/** One installed catalogue shared by browsing, goal building and session instructions. */
public final class ExerciseCatalogue {
 public static final class Entry {
  public final String id,name,kind,equipment,muscles,level,category;
  public final List<String> instructions;
  Entry(String id,String name,String kind,String equipment,String muscles,String level,String category,List<String> instructions){this.id=id;this.name=name;this.kind=kind;this.equipment=equipment;this.muscles=muscles;this.level=level;this.category=category;this.instructions=Collections.unmodifiableList(instructions);}
  public boolean camera(){return !kind.isEmpty();}
  public boolean bodyweight(){return equipment.equals("Bodyweight");}
  public boolean matches(String query){return (name+" "+equipment+" "+muscles+" "+category).toLowerCase(Locale.ROOT).contains(query);}
 }
 private static List<Entry> installed;
 public static synchronized List<Entry> load(Context context)throws Exception{
  if(installed!=null)return installed;
  List<Entry> all=new ArrayList<>();
  for(LocalTask t:LocalTask.ALL)if(!t.objects)all.add(new Entry("camera:"+t.id,t.name,t.id,"Bodyweight",muscles(t.id),"All levels","Camera tracking",Arrays.asList(t.guide)));
  try(InputStream in=context.getAssets().open("exercises/catalogue.json")){
   ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] b=new byte[16384];for(int n;(n=in.read(b))!=-1;)out.write(b,0,n);
   JSONArray data=new JSONArray(out.toString("UTF-8"));Set<String> ids=new HashSet<>();
   for(int i=0;i<data.length();i++){
    JSONObject r=data.getJSONObject(i);String id="reference:"+r.getString("id");if(!ids.add(id))continue;
    String equipment=r.isNull("equipment")?"Bodyweight":r.optString("equipment");if(equipment.equals("body only"))equipment="Bodyweight";
    List<String> steps=new ArrayList<>();JSONArray a=r.optJSONArray("instructions");if(a!=null)for(int j=0;j<a.length();j++)steps.add(a.getString(j));
    JSONArray m=r.optJSONArray("primaryMuscles");StringBuilder muscle=new StringBuilder();if(m!=null)for(int j=0;j<m.length();j++){if(j>0)muscle.append(", ");muscle.append(m.getString(j));}
    all.add(new Entry(id,r.getString("name"),"",title(equipment),title(muscle.toString()),title(r.optString("level")),title(r.optString("category")),steps));
   }
  }
  installed=Collections.unmodifiableList(all);return installed;
 }
 public static Entry find(Context c,String id)throws Exception{for(Entry e:load(c))if(e.id.equals(id))return e;throw new IllegalArgumentException("Exercise is unavailable");}
 static String title(String s){return s.isEmpty()?s:Character.toUpperCase(s.charAt(0))+s.substring(1);}
 static String muscles(String id){if(id.equals("squat")||id.equals("lunge")||id.equals("wallsit"))return "Legs · glutes";if(id.equals("pushup")||id.equals("kneepushup"))return "Chest · arms";if(id.equals("curl"))return "Arms";if(id.equals("raise")||id.equals("lateral"))return "Shoulders";if(id.equals("bridge"))return "Glutes · core";if(id.contains("plank"))return "Core";return "Full body";}
}
