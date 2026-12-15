import javax.swing.*;

public class OrdenNumerico {
    public static void main(String[] args) {

        String numeroUno = JOptionPane.showInputDialog("ingrese el numero uno");

        String numeroDos = JOptionPane.showInputDialog("ingrese el numero dos");


        double numero1 = Double.parseDouble(numeroUno);

        double numero2 = Double.parseDouble(numeroDos);

        double mayor = numero1 >= numero2 ? numero1 : numero2;
        double menor = numero1 >= numero2 ? numero2 : numero1;

        //double mayor = Math.max(numero1, numero2);
        //double menor = Math.min(numero1, numero2);

        System.out.println("El numero mayor es: " + mayor + " y el menor es: " + menor);



    }
}
