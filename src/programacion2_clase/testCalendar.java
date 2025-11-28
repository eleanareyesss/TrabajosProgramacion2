
package programacion2_clase;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class testCalendar {
    public static void main(String[] args) {
        Calendar hoy=Calendar.getInstance();
        System.out.println("Hoy: "+hoy.getTime());
        //FECHA ESPECIFICA
        Calendar Jbday=Calendar.getInstance();
        Jbday.set(2004, Calendar.MAY, 3);
        System.out.println("Ale nació en: "+Jbday.getTime());
        if(hoy.after(Jbday)){
            System.out.println("Si hoy es despues del nacimiento de Ale");
        }if(Jbday.before(hoy)){
            System.out.println("Si la fecha de Ale es antes de hoy");
        }if(hoy.getTimeInMillis()>=Jbday.getTimeInMillis()){
            System.out.println("Si hoy paso después que Ale nació");
        }
        //VALORES INDIVIDUALES
        System.out.println("Año: "+hoy.get(Calendar.YEAR));//AÑO QUE ESTAMOS
        System.out.println("Hoy: "+hoy.get(Calendar.DAY_OF_MONTH));//QUE DIA ES DEL MES 
        System.out.println("Hoy: "+hoy.get(Calendar.DAY_OF_WEEK));//QUE DIA DE SEMANA ES
        System.out.println("Hoy: "+hoy.get(Calendar.DAY_OF_WEEK_IN_MONTH));//QUE SEMANA DEL MES ESTAMOS
        System.out.println("Hoy: "+hoy.get(Calendar.DATE));//DIA DE HOY
        System.out.println("Hoy: "+hoy.get(Calendar.DAY_OF_YEAR));//NUMERO DE DIA DE TODO EL AÑO
        System.out.println("Hoy: "+hoy.get(Calendar.MONTH));//MES QUE ESTAMOS
        
        //AÑADIR O QUITAR
        hoy.add(Calendar.YEAR, 2);
        hoy.add(Calendar.MONTH, -6);
        System.out.println("Hoy en 2 años 6 meses atrás: "+hoy.getTime());
        
        //COMPROBAR LA FECHA DE NACIMIENTO
        Calendar hace=Calendar.getInstance();
        hace.add(Calendar.YEAR, -19);
        if(hace.after(Jbday))
            System.out.println("Han pasado 19 años desde que nació Ale");
        System.out.println("Mes de Ale: "+Jbday.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.CANADA));
     
        //PRUEBA
        Calendar Ebday=Calendar.getInstance();
        Ebday.set(2006, Calendar.MARCH, 1);
        System.out.println("ELEANA nació en: "+Ebday.getTime());
    }
}
