import java.util.Scanner;

public class ImprimirUnaX {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la X: ");
        int n = scanner.nextInt();

        // Si es cero (o negativo) no se puede dibujar
        if (n <= 0) {
            System.out.println("ERROR");
            return; // finaliza el programa
        }

        String[][] equis = new String[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || i + j == n - 1) {
                    equis[i][j] = "X";
                } else {
                    equis[i][j] = "_";
                }
                System.out.print(equis[i][j]);
            }
            System.out.println();
        }
    }
}