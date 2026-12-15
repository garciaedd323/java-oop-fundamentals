import javax.swing.*;

public class MenuProductos {
    public static void main(String[] args) {

        String option;

        do {
            option = JOptionPane.showInputDialog("ingrese un numero según la función deseada" +
                    "1 para actualizar, 2 para eliminar, 3 para crear, 4 para listar, 5 para salir");

            if ("1".equals(option)) {
                JOptionPane.showMessageDialog(null, "Se actualizó el producto correctamente");
            } else if ("2".equals(option)) {
                JOptionPane.showMessageDialog(null, "Se eliminó el producto correctamente");
            } else if ("3".equals(option)) {
                JOptionPane.showMessageDialog(null, "Se agregó el producto correctamente");
            } else if ("4".equals(option)) {
                JOptionPane.showMessageDialog(null, "Se listó el producto correctamente");
            } else if ("5".equals(option)) {
                JOptionPane.showMessageDialog(null, "Salida de la operación");
            }
        }while (option != null && !option.equals("5"));

        JOptionPane.showMessageDialog(null, "Has decido salir de la aplicación");

    }
}
