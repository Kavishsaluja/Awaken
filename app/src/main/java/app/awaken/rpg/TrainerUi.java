package app.awaken.rpg;
import android.app.Activity;import android.view.*;import android.widget.*;import android.graphics.*;
final class TrainerUi {
 static LinearLayout screen(Activity a,String title){LinearLayout outer=TrainingUi.root(a);String heading=title.equals("YOUR DAILY PLAN")?"Daily plan":title.equals("BUNDLED OFFLINE ENGINE")?"Camera diagnostics":title;TrainingUi.header(a,outer,heading,"");ScrollView scroll=new ScrollView(a);scroll.setVerticalScrollBarEnabled(false);LinearLayout body=SystemUi.column(a);body.setPadding(0,0,0,SystemUi.dp(a,20));scroll.addView(body);outer.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));return body;}

 static void text(LinearLayout body,String s){body.addView(SystemUi.label(body.getContext(),s,14,SystemUi.MUTED,false));SystemUi.gap(body,12);}
 static EditText input(LinearLayout c,String hint,String value,int type){EditText e=new EditText(c.getContext());e.setTextSize(16);e.setTextColor(SystemUi.INK);e.setHintTextColor(SystemUi.MUTED);e.setHint(hint);e.setInputType(type);e.setSingleLine(true);e.setText(value);c.addView(e,new LinearLayout.LayoutParams(-1,-2));SystemUi.gap(c,12);return e;}
}
