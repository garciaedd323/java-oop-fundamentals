import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class FechaEdad {
    public static void main(String[] args) throws ParseException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("ingrese su fecha de nacimiento");

        String fechaUno = scanner.nextLine();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

        Date fecha = format.parse(fechaUno);

        System.out.println("la fecha agregada es: " + fecha);

        Date fechaActual = new Date();

        System.out.println("fechaActual = " + fechaActual);

        Calendar nacimiento = Calendar.getInstance();
                nacimiento.setTime(fecha);

        Calendar hoy = Calendar.getInstance();
              hoy.setTime(fechaActual);

        int edad = hoy.get(Calendar.YEAR) - nacimiento.get(Calendar.YEAR);

        System.out.println("edad = " + edad);
    }
}
