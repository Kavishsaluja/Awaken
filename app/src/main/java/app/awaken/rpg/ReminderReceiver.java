package app.awaken.rpg;
import android.app.*;
import android.content.*;
import android.os.*;
import java.util.*;
public class ReminderReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){if(!c.getSharedPreferences("awaken",0).getBoolean("reminders",false))return;if(!Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())){NotificationManager m=c.getSystemService(NotificationManager.class);m.createNotificationChannel(new NotificationChannel("daily","Daily quests",NotificationManager.IMPORTANCE_DEFAULT));PendingIntent open=PendingIntent.getActivity(c,0,new Intent(c,MainActivity.class),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);try{m.notify(1,new Notification.Builder(c,"daily").setSmallIcon(app.awaken.rpg.R.drawable.system_glyph).setContentTitle("Your next small win is waiting").setContentText("Open Awaken and check in with your daily quests.").setContentIntent(open).setAutoCancel(true).build());}catch(SecurityException e){}}schedule(c);}
 static PendingIntent pending(Context c){return PendingIntent.getBroadcast(c,1,new Intent(c,ReminderReceiver.class).setAction("app.awaken.REMIND"),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 public static void schedule(Context c){Calendar time=Calendar.getInstance();time.set(Calendar.HOUR_OF_DAY,20);time.set(Calendar.MINUTE,0);time.set(Calendar.SECOND,0);if(time.getTimeInMillis()<=System.currentTimeMillis())time.add(Calendar.DATE,1);c.getSystemService(AlarmManager.class).setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,time.getTimeInMillis(),pending(c));}
 public static void cancel(Context c){c.getSystemService(AlarmManager.class).cancel(pending(c));}
}
