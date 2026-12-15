public class HistogramaImprimir {

    public static void main(String[] args) {

        int[] numeros = new int[12];

        numeros[0] = 1;
        numeros[1] = 6;
        numeros[3] = 3;
        numeros[4] = 4;
        numeros[5] = 5;
        numeros[6] = 6;
        numeros[7] = 6;
        numeros[8] = 8;
        numeros[9] = 3;
        numeros[10] = 4;
        numeros[11] = 6;

        int i = 0;
        StringBuilder numberOne = new StringBuilder();
        StringBuilder numberTwo = new StringBuilder();
        StringBuilder numberThree = new StringBuilder();
        StringBuilder numberFour = new StringBuilder();
        StringBuilder numberFive = new StringBuilder();
        StringBuilder numberSix = new StringBuilder();

        while (i < numeros.length) {
            switch (numeros[i]) {
                case 1:
                    numberOne.append("*");
                    break;
                case 2:
                    numberTwo.append("*");
                    break;
                case 3:
                    numberThree.append("*");
                    break;
                case 4:
                    numberFour.append("*");
                    break;
                case 5:
                    numberFive.append("*");
                    break;
                case 6:
                    numberSix.append("*");
                    break;
            }
            i++;
        }

        System.out.println("1: " + numberOne);
        System.out.println("2: " + numberTwo);
        System.out.println("3: " + numberThree);
        System.out.println("4: " + numberFour);
        System.out.println("5: " + numberFive);
        System.out.println("6: " + numberSix);






    }
}
