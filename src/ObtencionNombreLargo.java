import javax.swing.*;

public class ObtencionNombreLargo {
    public static void main(String[] args) {

        String nombreOne = JOptionPane.showInputDialog("ingrese el primer nombre");
        String nombreTwo = JOptionPane.showInputDialog("ingrese el segundo nombre");
        String nombreThree = JOptionPane.showInputDialog("ingrese el tercer nombre");

        JOptionPane.showMessageDialog(null,"Nombres completos\n" +
                "1. " + nombreOne + "\n"
                + "2. " + nombreTwo + "\n"
                + "3. " + nombreThree);

        String ExtensionNombreUno = Integer.toString(nombreOne.length());
        String ExtensionNombreTwo = Integer.toString(nombreTwo.length());
        String ExtensionNombreThree = Integer.toString(nombreThree.length());

        System.out.println("La longitud en caracteres del nombre uno es: " + ExtensionNombreUno);
        System.out.println("La longitud en caracteres del nombre dos es: " + ExtensionNombreTwo);
        System.out.println("La longitud en caracteres del nombre tres es: " + ExtensionNombreThree);

        String primero = nombreOne;

        if (nombreTwo.length() > primero.length()) {
            primero = nombreTwo;
        }
        if (nombreThree.length() > primero.length()) {
            primero = nombreThree;
        }


        System.out.println("El nombre que tiene una mayor extensión de caracteres es = " + primero);

    }
}
