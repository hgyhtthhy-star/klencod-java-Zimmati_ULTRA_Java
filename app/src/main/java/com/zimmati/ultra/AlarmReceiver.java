package com.zimmati.ultra;
import android.content.*;import android.app.*;import android.os.*;
public class AlarmReceiver extends BroadcastReceiver{
 public void onReceive(Context c,Intent i){String s=i.getStringExtra("title");if(s==null)s="موعد تذكير";NotificationManager n=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);if(Build.VERSION.SDK_INT>=26)n.createNotificationChannel(new NotificationChannel("zimmati_alarm","منبه ذمتي",NotificationManager.IMPORTANCE_HIGH));Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(c,"zimmati_alarm"):new Notification.Builder(c);b.setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("ذمّتي ULTRA").setContentText(s).setAutoCancel(true).setDefaults(Notification.DEFAULT_ALL);n.notify((int)System.currentTimeMillis(),b.build());}
}
