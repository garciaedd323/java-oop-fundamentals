import java.util.Locale;
import java.util.Scanner;

public class DetalleDeFactura {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el nombre de la factura o descripción");
        String name = scanner.nextLine();
        System.out.println("Ingrese precio del producto numero uno");
        double priceOne = scanner.nextDouble();
        System.out.println("Ingrese precio del producto numero dos");
        double priceTwo = scanner.nextDouble();

        double brutePrice = priceOne + priceTwo;

        double priceTaxes = brutePrice * 0.19;

        double totalPrice = brutePrice + priceTaxes;


        Locale co = Locale.forLanguageTag("es-CO");
        System.out.printf(co,
                "La factura %s tiene un total bruto de %,.2f, con un impuesto de %,.2f y el monto después del impuesto es de %,.2f%n",
                name, brutePrice, priceTaxes, totalPrice);

    }
}
