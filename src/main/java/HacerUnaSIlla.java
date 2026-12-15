import java.util.Arrays;
import java.util.Scanner;

public class HacerUnaSIlla {

    public static void main(String[] args) {

        Scanner a = new Scanner(System.in);

        System.out.println("Ingrese un número para determinar el tamaño de la matriz");

        int n = a.nextInt();

        int[][] chair = new int[n][n];


        int i;
        int j;
        int medium = n / 2;
        for(i = 0; i < chair.length; i++){
            for(j = 0; j < chair[i].length; j++){
                if(j == 0 ){
                    chair [i][j] = 1;
                }

                if (i == medium){
                    chair [i][j] = 1;
                }

                if (j == n -1 && i >medium){
                    chair [i][j] = 1;
                }

                System.out.print(chair[i][j] + " ");
            }

            System.out.println();

        }

    }

}
