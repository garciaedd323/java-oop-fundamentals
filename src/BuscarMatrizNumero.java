public class BuscarMatrizNumero {

    public static void main(String[] args) {

        int[][] matrizDeEnteros = {
                {35, 67, 45, 3, 25},
                {2, 12, 36, 12, 9},
                {62, 5, 28, 22, 24}
        };

        int elementoBuscar = 25;
        boolean encontrado = false;

        int i;
        int j = 0;

         buscar: for ( i = 0; i < matrizDeEnteros.length; i++){
            for (j = 0; j < matrizDeEnteros[i].length; j++){
                if (matrizDeEnteros[i][j] == elementoBuscar){
                    encontrado = true;
                    break buscar;
                }

            }
        }

        if (encontrado){
            System.out.println("Número encontrado: " + elementoBuscar + " en las coordenadas " + i + "," + j);
        }else {
            System.out.println(" No se encontró en la matriz");
        }

    }
}
