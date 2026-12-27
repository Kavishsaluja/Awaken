package app.awaken.rpg;

import android.app.*;
import android.content.*;
import android.os.*;
import android.text.*;
import android.view.*;
import android.widget.*;
import java.util.*;

/** Installed exercises can be searched, inspected and added directly to the quest line. */
public final class ExerciseLibraryActivity extends Activity {
 final List<ExerciseCatalogue.Entry> entries=new ArrayList<>(),shown=new ArrayList<>();
 EditText search;TextView count,empty;ListView list;BaseAdapter adapter;LinearLayout filters;
 int selectedFilter;boolean closed,loading;String restoredQuery="";final Handler ui=new Handler();
 public void onCreate(Bundle state){
  super.onCreate(state);if(state!=null){selectedFilter=state.getInt("filter",0);restoredQuery=state.getString("query","");}
  LinearLayout root=TrainingUi.root(this);TrainingUi.header(this,root,"Exercise library","OFFLINE");
  TextView title=TrainingUi.text(this,"Find your\nnext challenge.",33,true);title.setLineSpacing(0,1.03f);root.addView(title);SystemUi.gap(root,18);
  search=new EditText(this);search.setTextColor(-1);search.setHintTextColor(TrainingUi.SECONDARY);search.setTextSize(15);search.setSingleLine(true);search.setHint("Search exercise, muscle, equipment");search.setPadding(TrainingUi.d(this,16),0,TrainingUi.d(this,16),0);search.setBackground(TrainingUi.surface(this,false));search.setContentDescription("Search exercises");root.addView(search,new LinearLayout.LayoutParams(-1,TrainingUi.d(this,52)));SystemUi.gap(root,14);
  HorizontalScrollView filterScroll=new HorizontalScrollView(this);filterScroll.setHorizontalScrollBarEnabled(false);filters=SystemUi.row(this);String[] labels={"All","Camera","Bodyweight","Equipment"};for(int i=0;i<labels.length;i++){final int index=i;TextView chip=TrainingUi.chip(this,labels[i],selectedFilter==i,()->{selectedFilter=index;filter();});LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-2,-2);if(i>0)p.leftMargin=TrainingUi.d(this,8);filters.addView(chip,p);}filterScroll.addView(filters);root.addView(filterScroll);SystemUi.gap(root,14);
  count=TrainingUi.meta(this,"Loading installed exercises…");count.setMinHeight(TrainingUi.d(this,30));root.addView(count);TrainingUi.divider(root);
  FrameLayout area=new FrameLayout(this);list=new ListView(this);list.setDivider(null);list.setCacheColorHint(0xff000000);list.setSelector(new android.graphics.drawable.ColorDrawable(0x22ffffff));list.setVerticalScrollBarEnabled(false);list.setContentDescription("Available exercises");
  adapter=new BaseAdapter(){public int getCount(){return shown.size();}public Object getItem(int i){return shown.get(i);}public long getItemId(int i){return shown.get(i).id.hashCode();}public View getView(int i,View recycled,ViewGroup parent){
   LinearLayout row;if(recycled instanceof LinearLayout)row=(LinearLayout)recycled;else{row=SystemUi.row(ExerciseLibraryActivity.this);row.setPadding(0,TrainingUi.d(ExerciseLibraryActivity.this,17),0,TrainingUi.d(ExerciseLibraryActivity.this,17));LinearLayout words=SystemUi.column(ExerciseLibraryActivity.this);TextView name=TrainingUi.text(ExerciseLibraryActivity.this,"",16,true);name.setMaxLines(2);name.setEllipsize(TextUtils.TruncateAt.END);words.addView(name);SystemUi.gap(words,6);TextView info=TrainingUi.text(ExerciseLibraryActivity.this,"",12,false);info.setTextColor(TrainingUi.SECONDARY);info.setMaxLines(2);words.addView(info);row.addView(words,new LinearLayout.LayoutParams(0,-2,1));TextView next=TrainingUi.text(ExerciseLibraryActivity.this,"+",25,false);next.setGravity(Gravity.CENTER);row.addView(next,new LinearLayout.LayoutParams(TrainingUi.d(ExerciseLibraryActivity.this,44),TrainingUi.d(ExerciseLibraryActivity.this,48)));}
   ExerciseCatalogue.Entry entry=shown.get(i);LinearLayout words=(LinearLayout)row.getChildAt(0);((TextView)words.getChildAt(0)).setText(entry.name);((TextView)words.getChildAt(2)).setText(entry.camera()?"Camera tracking  ·  "+entry.muscles:entry.equipment+"  ·  "+entry.muscles);row.setContentDescription("Choose "+entry.name+". "+(entry.camera()?"Camera tracking available":"Timer or self log"));return row;
  }};
  list.setAdapter(adapter);list.setOnItemClickListener((p,v,i,id)->ExerciseQuestActivity.open(this,shown.get(i).id,-1));area.addView(list,new FrameLayout.LayoutParams(-1,-1));empty=TrainingUi.text(this,"",16,false);empty.setTextColor(TrainingUi.SECONDARY);empty.setGravity(Gravity.CENTER);empty.setPadding(12,24,12,24);area.addView(empty,new FrameLayout.LayoutParams(-1,-1));root.addView(area,new LinearLayout.LayoutParams(-1,0,1));
  TrainingUi.divider(root);SystemUi.gap(root,12);root.addView(TrainingUi.meta(this,"Choose an exercise. Make it your own."));
  search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int c,int f){}public void afterTextChanged(Editable e){}public void onTextChanged(CharSequence s,int a,int b,int c){filter();}});search.setText(restoredQuery);load();
 }
 void load(){if(loading)return;loading=true;new Thread(()->{try{List<ExerciseCatalogue.Entry> data=ExerciseCatalogue.load(this);ui.post(()->{if(closed)return;loading=false;entries.clear();entries.addAll(data);filter();});}catch(Exception e){ui.post(()->{if(closed)return;loading=false;count.setText("Couldn't load exercises");empty.setText("Tap to try loading the installed library again.");empty.setOnClickListener(v->load());empty.setVisibility(View.VISIBLE);});}},"ExerciseCatalogue").start();}
 void filter(){String query=search.getText().toString().trim().toLowerCase(Locale.ROOT);shown.clear();for(ExerciseCatalogue.Entry entry:entries){if(selectedFilter==1&&!entry.camera()||selectedFilter==2&&!entry.bodyweight()||selectedFilter==3&&entry.bodyweight())continue;if(entry.matches(query))shown.add(entry);}TrainingUi.state(filters,selectedFilter);adapter.notifyDataSetChanged();if(loading){count.setText("Loading installed exercises…");empty.setText("");}else{count.setText(shown.size()+" exercises  ·  "+(selectedFilter==1?"Live camera counting":"Installed on your phone"));empty.setText("No exercises found.\nTry a muscle, movement or equipment name.");}empty.setVisibility(shown.isEmpty()?View.VISIBLE:View.GONE);}
 protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==842&&result==RESULT_OK){setResult(RESULT_OK,data);finish();}}
 protected void onSaveInstanceState(Bundle state){super.onSaveInstanceState(state);state.putString("query",search.getText().toString());state.putInt("filter",selectedFilter);}
 protected void onDestroy(){closed=true;ui.removeCallbacksAndMessages(null);super.onDestroy();}
}
