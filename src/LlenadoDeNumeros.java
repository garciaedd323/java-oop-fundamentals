import java.util.Scanner;

public class LlenadoDeNumeros {
    public static void main(String[] args) {

        Scanner a = new Scanner(System.in);

        int[] numeros = new int[10];

        System.out.println("Ingrese 10 números enteros: ");

        int i;
        for(i = 0; i < numeros.length; i++){
            numeros[i] = a.nextInt();
        }

        for (i = 0; i < numeros.length; i++) {
            System.out.println("Los diez números ingresados son: " + i + ": " + numeros[i]);
        }

        int reverse = 1;
        int numLast;
        int numfirst;
        int firstNumber;
        for(i = 0; i < numeros.length; i++){
            numLast = numeros.length - reverse;
            int lastNumber = numeros[numLast];
            numfirst = numeros[i];
            reverse++;
            System.out.println("numero en orden solicitado final: " + lastNumber);
            System.out.println("numero en orden solicitado inicial: " + numfirst);

        }

    }
}
