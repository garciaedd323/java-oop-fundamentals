import javax.swing.*;

public class TanqueGasolina {
    public static void main(String[] args) {

        String capacidad = JOptionPane.showInputDialog("Indique la medida actual en litros");

        double medidaCapacidad = Double.parseDouble(capacidad);

        if (medidaCapacidad == 70) {
            System.out.println("Estanque lleno");
        } else if (medidaCapacidad >= 60 && medidaCapacidad < 70) {
            System.out.println("Estanque casi lleno");
        } else if (medidaCapacidad >= 40 && medidaCapacidad < 60) {
            System.out.println("Estanque 3/4");
        } else if (medidaCapacidad >= 35 && medidaCapacidad < 40) {
            System.out.println("Medio estanque");
        } else if (medidaCapacidad >= 20 && medidaCapacidad < 35) {
            System.out.println("Suficiente");
        } else if (medidaCapacidad >= 1 && medidaCapacidad < 20) {
            System.out.println("Insuficiente");
        }

    }
}
