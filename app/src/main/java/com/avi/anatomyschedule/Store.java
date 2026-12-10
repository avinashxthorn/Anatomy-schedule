package com.avi.anatomyschedule;
import android.content.*;import java.time.*;import java.util.*;
final class Store{
 final SharedPreferences p;
 Store(Context c){p=c.getSharedPreferences("planner",Context.MODE_PRIVATE);}
 LocalDate start(){try{return LocalDate.parse(p.getString("start",""));}catch(Exception e){LocalDate d=Plan.defaultStart(LocalDate.now());p.edit().putString("start",d.toString()).apply();return d;}}
 void start(LocalDate d){p.edit().putString("start",d.toString()).apply();}
 boolean done(Plan.Slot s){return p.getBoolean("done_"+s.id(),false);}
 void done(Plan.Slot s,boolean v){p.edit().putBoolean("done_"+s.id(),v).apply();}
 int count(int day){int n=0;for(Plan.Slot s:Plan.study(day))if(done(s))n++;return n;}
 int count(){int n=0;for(int d=0;d<10;d++)n+=count(d);return n;}
 int minutes(){int n=0;for(int d=0;d<10;d++)for(Plan.Slot s:Plan.study(d))if(done(s))n+=s.minutes();return n;}
 boolean reminders(){return p.getBoolean("reminders",false);}
 void reminders(boolean b){p.edit().putBoolean("reminders",b).apply();}
 int lead(){return p.getInt("lead",5);}
 void lead(int v){p.edit().putInt("lead",v).apply();}
 String notes(int d){return p.getString("note_"+d,"");}
 void note(int d,String s){p.edit().putString("note_"+d,s).apply();}
 int score(int d){return p.getInt("score_"+d,-1);}
 void score(int d,int n){p.edit().putInt("score_"+d,n).apply();}
 void reset(){SharedPreferences.Editor e=p.edit();for(String k:p.getAll().keySet())if(k.startsWith("done_")||k.startsWith("note_")||k.startsWith("score_"))e.remove(k);e.apply();}
}
