import java.util.Scanner;

public class LoginWithCredenciales {
    public static void main(String[] args) {

        String name = "Edward";
        String password = "12345";

        Scanner scanner = new Scanner (System.in);

        System.out.println("Ingrese el nombre");

        String u = scanner.next();

        System.out.println("Ingrese la contraseña");

        String p = scanner.next();

        boolean esAuth = name.equals(u) && password.equals(p);

        if(esAuth){
            System.out.println("Bienvenido usuario ".concat(u));
        }else {
            System.out.println("Lo siento, no coincide los datos ingresados");
        }


    }

}
