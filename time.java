import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class time{
    public static void main(String[] args) {

        Date d=new Date();

        //System.out.println(System.currentTimeMillis());

        GregorianCalendar gd=new GregorianCalendar();

       // System.out.println(gd.getWeekYear());

      //  gd.setTimeZone(TimeZone.getTimeZone("America/los_Angeles"));

        TimeZone tz=gd.getTimeZone();
        
       // System.out.println(tz.getID());

        LocalDate ld=LocalDate.of(2020, 03, 14);

        LocalDate ld1=ld.minusMonths(2);

       // System.out.println(ld1.getMonth());

        LocalTime lt=LocalTime.now();

        //System.out.println(lt.plusMinutes(20));

        ZonedDateTime ldt=ZonedDateTime.now();

        //System.out.println(ldt.getDayOfMonth());

        //System.out.println(ldt.getZone());

        Period p=Period.of(2,2,2);

       // System.out.println(p.getDays());

       DateTimeFormatter df=DateTimeFormatter.ofPattern("dd/MM/yyyy hh.mm.ss z Z ");

       System.out.println(df.format(ldt));

       System.out.println(ldt.getChronology());






        


        
    }
}


