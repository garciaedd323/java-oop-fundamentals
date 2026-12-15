import java.util.Scanner;

public class EstadisticoNumeros {
    public static void main(String[] args) {

        Scanner j = new Scanner(System.in);
        System.out.println("Ingrese 7 números (positivos, negativos o cero)");

        int[] numeros = new int[7];

        int i;
        double number = 0;
        double negativeNumber = 0;
        int contador = 0;
        int contadorTwo = 0;
        double finalNumber;
        double finalNumberNegative;
        int contadorThree = 0;
        for(i = 0; i < numeros.length; i++){
            numeros[i] = j.nextInt();
            if( numeros[i] < 0 ){
                number = number + numeros[i];
                contador++;
            }else if (numeros[i] > 0){
                negativeNumber = negativeNumber + numeros[i];
                contadorTwo++;
            }else {
                contadorThree++;

            }

        }

        if (contador > 0) {
            finalNumber = number / contador;
            System.out.println("El promedio de los números negativos ingresados es = " + finalNumber);
        } else {
            System.out.println("No se ingresaron números negativos.");
        }

        if (contadorTwo > 0) {
            finalNumberNegative = negativeNumber / contadorTwo;
            System.out.println("El promedio de los números positivos ingresados es = " + finalNumberNegative);
        } else {
            System.out.println("No se ingresaron números positivos.");
        }

        System.out.println("El número de números con valor cero es de: " + contadorThree);

    }
}
