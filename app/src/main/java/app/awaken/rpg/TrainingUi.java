package app.awaken.rpg;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.os.Build;
import android.view.*;
import android.widget.*;

/** Quiet native training surfaces: ink, type, spacing and a single white action. */
final class TrainingUi {
 static final int SECONDARY=0xffa3a3a3,LINE=0xff303030;
 static int d(Context c,float n){return SystemUi.dp(c,n);}
 static TextView text(Context c,String s,int size,boolean bold){TextView t=SystemUi.label(c,s,size,Color.WHITE,bold);t.setTypeface(Typeface.create(bold?"sans-serif-medium":"sans-serif",0));return t;}
 static TextView meta(Context c,String s){TextView t=text(c,s,11,false);t.setTextColor(SECONDARY);t.setLetterSpacing(.09f);return t;}
 static Drawable surface(Context c,boolean selected){GradientDrawable shape=new GradientDrawable();shape.setColor(Color.BLACK);shape.setCornerRadius(d(c,12));shape.setStroke(d(c,1),selected?Color.WHITE:LINE);return shape;}
 static TextView chip(Context c,String s,boolean selected,Runnable run){TextView t=text(c,s,13,selected);t.setGravity(Gravity.CENTER);t.setPadding(d(c,14),d(c,10),d(c,14),d(c,10));t.setMinHeight(d(c,48));GradientDrawable g=new GradientDrawable();g.setColor(selected?Color.WHITE:Color.BLACK);g.setCornerRadius(d(c,22));g.setStroke(d(c,1),selected?Color.WHITE:LINE);t.setTextColor(selected?Color.BLACK:Color.WHITE);t.setBackground(new RippleDrawable(android.content.res.ColorStateList.valueOf(0x22ffffff),g,null));t.setOnClickListener(v->{SystemUi.feedback(t);SystemAudio.play(c,R.raw.ui_tap);run.run();});SystemUi.press(t);return t;}
 static TextView button(Context c,String s,boolean primary,Runnable run){TextView t=SystemUi.button(c,s,primary,run);t.setTypeface(Typeface.create("sans-serif-medium",0));GradientDrawable g=new GradientDrawable();g.setColor(primary?Color.WHITE:Color.BLACK);g.setCornerRadius(d(c,12));g.setStroke(d(c,1),primary?Color.WHITE:LINE);t.setBackground(new RippleDrawable(android.content.res.ColorStateList.valueOf(0x33aaaaaa),g,null));t.setMinHeight(d(c,54));return t;}
 static LinearLayout root(Activity a){a.getWindow().setStatusBarColor(Color.BLACK);a.getWindow().setNavigationBarColor(Color.BLACK);LinearLayout root=SystemUi.column(a);int p=d(a,22);root.setPadding(p,d(a,10),p,d(a,12));root.setBackgroundColor(Color.BLACK);if(Build.VERSION.SDK_INT>=35)root.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets z=i.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());v.setPadding(p+z.left,d(a,10)+z.top,p+z.right,d(a,12)+z.bottom);return i;});a.setContentView(root);SystemMotion.window(a);root.requestApplyInsets();return root;}
 static void header(Activity a,LinearLayout root,String title,String kicker){LinearLayout row=SystemUi.row(a);TextView back=text(a,"‹",32,false);back.setGravity(Gravity.CENTER);back.setContentDescription("Back");back.setOnClickListener(v->a.finish());row.addView(back,new LinearLayout.LayoutParams(d(a,48),d(a,48)));TextView name=text(a,title,17,true);row.addView(name,new LinearLayout.LayoutParams(0,-2,1));if(!kicker.isEmpty())row.addView(meta(a,kicker));else row.addView(new AwakenMarkView(a),new LinearLayout.LayoutParams(d(a,26),d(a,26)));root.addView(row);SystemUi.gap(root,16);}
 static void divider(LinearLayout root){View v=new View(root.getContext());v.setBackgroundColor(LINE);root.addView(v,new LinearLayout.LayoutParams(-1,d(root.getContext(),1)));}
 static void section(LinearLayout root,String title){SystemUi.gap(root,24);root.addView(meta(root.getContext(),title));SystemUi.gap(root,12);}
 static LinearLayout segmented(LinearLayout parent,String[] choices,int selected,java.util.function.IntConsumer pick){Context c=parent.getContext();LinearLayout row=SystemUi.row(c);for(int i=0;i<choices.length;i++){final int index=i;LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);if(i>0)p.leftMargin=d(c,8);row.addView(chip(c,choices[i],selected==i,()->pick.accept(index)),p);}parent.addView(row);return row;}
 static void state(LinearLayout row,int selected){Context c=row.getContext();for(int i=0;i<row.getChildCount();i++){TextView t=(TextView)row.getChildAt(i);GradientDrawable g=new GradientDrawable();g.setColor(i==selected?Color.WHITE:Color.BLACK);g.setCornerRadius(d(c,22));g.setStroke(d(c,1),i==selected?Color.WHITE:LINE);t.setBackground(g);t.setTextColor(i==selected?Color.BLACK:Color.WHITE);t.setSelected(i==selected);}}
}
