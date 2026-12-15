import javax.swing.*;

public class MultiplicadorNumeros {
    public static void main(String[] args) {

        String numberOne = JOptionPane.showInputDialog("Ingrese un número positivo o negativo para multiplicar");

        String numberTwo = JOptionPane.showInputDialog("Ingrese un segundo número positivo o negativo para multiplicar");

        int numberTwoInt = Integer.parseInt(numberTwo);

        int numberOneInt = Integer.parseInt(numberOne);

        boolean finalNegativo = ( numberOneInt < 0 && numberTwoInt > 0) || (numberOneInt > 0 && numberTwoInt < 0);

        if( numberOneInt < 0){
            numberOneInt = -numberOneInt;
        }

        if(numberTwoInt < 0){
            numberTwoInt = -numberTwoInt;
        }

        int i;

        int numberFinalResult = 0;

        for( i = 0; i < numberTwoInt; i++) {
            numberFinalResult = numberOneInt + numberFinalResult;
        }

        if(finalNegativo){
            numberFinalResult = -numberFinalResult;

        }

        JOptionPane.showMessageDialog(null, "el resultado es: " + numberFinalResult);


    }
}
