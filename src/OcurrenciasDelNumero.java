import java.util.Scanner;

public class OcurrenciasDelNumero {

    public static void main(String[] args) {

        int[] numeros = new int[10];

        numeros [0] = 1;
        numeros [1] = 2;
        numeros [2] = 3;
        numeros [3] = 3;
        numeros [4] = 3;
        numeros [5] = 3;
        numeros [6] = 4;
        numeros [7] = 2;
        numeros [8] = 4;
        numeros [9] = 8;

        int i;
        int j;
        int count = 0;
        int numberFinal = 0;

        int maxFinalCount = 0;


        for(i = 0; i < numeros.length; i++){
            for(j = i + 1; j < numeros.length; j++){
                if (numeros[i] == numeros[j]) {
                    count++;
                }else {
                    count = 1;
                }

                if(count > maxFinalCount){
                    maxFinalCount = count;
                    numberFinal = numeros[i];
                }
            }


        }



        System.out.println("El numero de ocurrencias es " +maxFinalCount+ " y el número que más se repite es " + numberFinal);


    }
}
