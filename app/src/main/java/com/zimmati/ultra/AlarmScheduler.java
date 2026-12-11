package com.zimmati.ultra;
import android.app.*;import android.content.*;import android.os.*;
public class AlarmScheduler{
 public static void set(Context c,long when,String title){AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);Intent i=new Intent(c,AlarmReceiver.class);i.putExtra("title",title);PendingIntent p=PendingIntent.getBroadcast(c,77,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);if(Build.VERSION.SDK_INT>=23){if(Build.VERSION.SDK_INT>=31&&!a.canScheduleExactAlarms())a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when,p);else a.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when,p);}else a.setExact(AlarmManager.RTC_WAKEUP,when,p);}
}
