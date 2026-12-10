package com.avi.anatomyschedule;
import android.app.*;import android.content.*;import android.os.Build;import java.time.*;
public class Reminders extends BroadcastReceiver {
 static final String CHANNEL="study", ACTION="com.avi.anatomyschedule.REMIND";
 static void channel(Context c){NotificationManager nm=c.getSystemService(NotificationManager.class);nm.createNotificationChannel(new NotificationChannel(CHANNEL,"Study reminders",NotificationManager.IMPORTANCE_HIGH));}
 static PendingIntent alarm(Context c,int id,int flags){return PendingIntent.getBroadcast(c,id,new Intent(c,Reminders.class).setAction(ACTION).putExtra("id",id),flags|PendingIntent.FLAG_IMMUTABLE);}
 static void schedule(Context c){
  Store store=new Store(c); AlarmManager am=c.getSystemService(AlarmManager.class);
  for(int d=0;d<10;d++)for(Plan.Slot s:Plan.study(d)){
   PendingIntent old=alarm(c,s.id(),PendingIntent.FLAG_NO_CREATE);if(old!=null){am.cancel(old);old.cancel();}
   if(!store.reminders()||store.done(s))continue;
   long at=Plan.at(store.start().plusDays(d),s.start).minusMinutes(store.lead()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
   if(at<=System.currentTimeMillis())continue;
   PendingIntent pi=alarm(c,s.id(),PendingIntent.FLAG_UPDATE_CURRENT);
   try{if(Build.VERSION.SDK_INT<31||am.canScheduleExactAlarms())am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,pi);else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,pi);}
   catch(SecurityException e){am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,pi);}
  }
 }
 static void notifyNow(Context c,String title,String body,int id,int day){
  channel(c);NotificationManager nm=c.getSystemService(NotificationManager.class);
  if(!nm.areNotificationsEnabled())return;
  Intent open=new Intent(c,MainActivity.class).putExtra("day",day).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP);
  PendingIntent pi=PendingIntent.getActivity(c,id,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  Notification n=new Notification.Builder(c,CHANNEL).setSmallIcon(R.drawable.ic_app).setContentTitle(title).setContentText(body).setStyle(new Notification.BigTextStyle().bigText(body)).setContentIntent(pi).setAutoCancel(true).setCategory(Notification.CATEGORY_REMINDER).build();
  try{nm.notify(id,n);}catch(SecurityException ignored){}
 }
 @Override public void onReceive(Context c,Intent i){
  if(!ACTION.equals(i.getAction())){schedule(c);return;}
  Store st=new Store(c);if(!st.reminders())return;int id=i.getIntExtra("id",-1),d=id/100;
  for(Plan.Slot s:Plan.study(d))if(s.id()==id&&!st.done(s)){
   LocalDate date=st.start().plusDays(d);LocalDateTime now=LocalDateTime.now();
   if(now.isBefore(Plan.at(date,s.start).minusMinutes(st.lead()+1))||!now.isBefore(Plan.at(date,s.end)))return;
   notifyNow(c,"Time to study • Day "+(d+1),Plan.time(s.start)+" — "+s.title,id,d);return;
  }
 }
}
