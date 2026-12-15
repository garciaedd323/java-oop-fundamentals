import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class NumeroMasAlto {
    public static void main(String[] args) {

        int[] numeros = new int[7];

        Scanner s = new Scanner(System.in);



        System.out.println(" Ingrese los 7 números para arreglo: ");


        int i;
        int number = 99;
        int maxNumber = 0;
        for(i = 0; i < numeros.length; i++){
            numeros[i]= s.nextInt();

            //    5          99
            //    85         5
            //    42         85
            //    12         42
            if(numeros[i] < number && !(numeros[i] == numeros[0])){

                System.out.println("El numero mayor ingresado en el array es: " + number);

            }else {
                maxNumber = numeros[i];
                number = maxNumber;
                System.out.println("El numero mayor ingresado en el array es: " + maxNumber);
            }

            System.out.println("Números ingresados son " + Arrays.toString(numeros) );

        }





    }
}
