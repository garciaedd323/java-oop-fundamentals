import java.util.Arrays;
import java.util.Scanner;

public class NumeroMenor {
    public static void main(String[] args) {

        int menor = Integer.MAX_VALUE;
        int[] groupNumber = new int [10];
        int i;
        for(i = 0; i < 6; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Ingrese un numero entero a comparar");
            int number = scanner.nextInt();
            groupNumber[i] = number;

            if(number < menor) {
                menor = number;
            }

            System.out.println("Los números son: " + (i + 1) +". " + Arrays.toString(groupNumber));
            System.out.println("El numero menor hasta el momento es: " + menor);
        }



    }
}
