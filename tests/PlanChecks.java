import com.avi.anatomyschedule.Plan;
import java.time.*;import java.util.*;
public class PlanChecks{
 static int passed=0;
 static void check(String name,boolean ok){if(!ok)throw new AssertionError(name);System.out.println("PASS "+(++passed)+": "+name);}
 public static void main(String[] a){
 check("10 days and invalid days safe",Plan.TITLES.length==10&&Plan.study(-1).isEmpty()&&Plan.study(10).isEmpty());
 check("98 study sessions",Plan.total()==98);
 Set<Integer> ids=new HashSet<>();boolean unique=true,positive=true,continuous=true,meals=true,rest=true,studyOutside=true;int total=0;
 for(int d=0;d<10;d++){int last=0;Set<String> m=new HashSet<>();for(Plan.Slot s:Plan.timeline(d)){unique&=ids.add(s.id());positive&=s.end>s.start;continuous&=s.start==last;last=s.end;if(!s.study)m.add(s.start+":"+s.end+":"+s.title);else{total+=s.minutes();studyOutside&=(s.end<=1020||s.start>=1230)&&s.start>=360;}}continuous&=last==1440;meals&=m.contains("540:560:Breakfast")&&m.contains("720:750:Lunch")&&m.contains("1200:1230:Dinner");rest&=m.contains("0:360:Sleep")&&m.contains("1020:1200:Relax — no study");}
 check("Unique IDs",unique);check("Positive durations and complete non-overlapping 24h timeline",positive&&continuous);
 check("All three fixed meals",meals);check("Fixed sleep and relaxation",rest&&studyOutside);
 check("Two 180-minute mock sessions",Plan.study(8).get(4).minutes()==180&&Plan.study(9).get(4).minutes()==180);
 check("Paper allocation",Plan.paper(0).equals("Paper I")&&Plan.paper(3).equals("Paper I")&&Plan.paper(4).equals("Paper II")&&Plan.paper(8).equals("Paper II")&&Plan.paper(9).equals("Paper I"));
 check("Date rollover and date arithmetic",Plan.defaultStart(LocalDate.of(2026,12,10)).equals(LocalDate.of(2027,10,11))&&Plan.day(LocalDate.of(2027,10,11),LocalDate.of(2027,10,21))==10);
 check("Minutes and clock display",total==Plan.totalMinutes()&&Plan.time(540).equals("9:00 AM")&&Plan.time(1440).equals("12:00 AM")&&Plan.time(1200).equals("8:00 PM"));
 }
}
