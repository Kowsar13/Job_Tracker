package app.jobs;
import android.app.*;import android.content.*;import android.os.Build;import org.json.*;
public class Alarm extends BroadcastReceiver{
 static PendingIntent pi(Context c,int i,String x){return PendingIntent.getBroadcast(c,i,new Intent(c,Alarm.class).putExtra("x",x).putExtra("i",i),PendingIntent.FLAG_UPDATE_CURRENT|0x04000000);}
 static void set(Context c,String j){try{AlarmManager m=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);SharedPreferences p=c.getSharedPreferences("r",0);
  for(int i=0;i<p.getInt("n",0);i++)m.cancel(pi(c,i,""));
  JSONArray a=new JSONArray(j);int n=Math.min(a.length(),400);
  for(int i=0;i<n;i++){JSONObject o=a.getJSONObject(i);if(o.getLong("t")>System.currentTimeMillis())m.set(AlarmManager.RTC_WAKEUP,o.getLong("t"),pi(c,i,o.getString("x")));}
  p.edit().putInt("n",n).apply();}catch(Exception e){}}
 public void onReceive(Context c,Intent in){
  if(Intent.ACTION_BOOT_COMPLETED.equals(in.getAction())){set(c,c.getSharedPreferences("r",0).getString("j","[]"));return;}
  try{NotificationManager m=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);
  Notification.Builder b=new Notification.Builder(c).setSmallIcon(android.R.drawable.ic_popup_reminder).setContentTitle("Personal Job Tracker").setContentText(in.getStringExtra("x")).setStyle(new Notification.BigTextStyle().bigText(in.getStringExtra("x"))).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(c,0,new Intent(c,Main.class),0x04000000));
  if(Build.VERSION.SDK_INT>=26){Class<?> k=Class.forName("android.app.NotificationChannel");Object ch=k.getConstructor(String.class,CharSequence.class,int.class).newInstance("r","Reminders",3);
   NotificationManager.class.getMethod("createNotificationChannel",k).invoke(m,ch);Notification.Builder.class.getMethod("setChannelId",String.class).invoke(b,"r");}
  m.notify(in.getIntExtra("i",0),b.build());}catch(Exception e){}}
}
