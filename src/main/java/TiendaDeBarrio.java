import java.util.Scanner;

public class TiendaDeBarrio {

    public static void main(String[] args) {
        String[] productos = {"Pera", "Manzana", "kiwi", "Banano", "Uva"};
        double[] precios = {2500, 1800, 3200, 1500, 4000};
        int[] stock = {10,0, 25, 8, 3};

        int i;
        for(i = 0; i < productos.length ; i++){
            System.out.println("El producto: " + productos[i] + " con valor: $" + precios[i] + " y unidades: " + stock[i]);
        }

        for(i = 0; i < productos.length ; i+=2){
            System.out.println("Los productos pares son: " + productos[i]);

        }

        int j;
        for(j = productos.length - 1; j >= 0 ; j--){
            System.out.println("El producto: " + productos[j] + " con valor: $" + precios[j] + " y unidades: " + stock[j]);
        }

        //nivel2

        Scanner s = new Scanner(System.in);

        System.out.println("ingresa la fruta que necesita del estante! ");

        String productoId = s.nextLine();

        boolean comprobado = false;

        for(i = 0; i < 5 ; i++) {
            if (productoId.equals(productos[i])) {
                System.out.println("El producto que elegiste esta disponible con el ID: " + i);
                System.out.println("El valor de dicho producto es $" + precios[i] + " y hay " + stock[i] + " Unidades" );
                comprobado = true;
                break;
            }
        }

        if(!comprobado){
            System.out.println("No tenemos ese producto");
        }
        
        int contador = 0;
        for(i = 0; i < 5 ; i++){
           if(stock[i] == 0) {
               contador++;
               System.out.println("El numero de productos en stock es de = " + contador);
           }
        }

        //calcular precio

        int k;
        double suma = 0;
        double number = 2000;
        double numberMax = 0;
        String productoMin = "";
        String productoMax = "";
        double stockFinal = 0;
        double sumatoriaInventario = 0;
        for(k = 0; k < productos.length; k++){
            sumatoriaInventario = precios[k] * stock[k];
            stockFinal = sumatoriaInventario + stockFinal;


            suma = precios[k] + suma;
            if(precios[k] < number){
                 number = precios[k];
                 productoMin = productos[k];
            }else {
              numberMax = precios[k];
              productoMax = productos[k];
            }
        }
        System.out.println("El valor mínimo es  = " + number + " del producto " + productoMin);
        System.out.println("El valor mínimo es  = " + numberMax + " del producto " + productoMax);
        double sumaTotal = suma / productos.length;
        System.out.println("El precio promedio de los productos es: " + sumaTotal);
        System.out.println("El valor total del inventario es de: " + stockFinal);

        // Nivel 4 Modificar

        int l;
        double descuento = 0;
        for (l = 0; l < productos.length; l++){
            descuento = precios[l] * 0.10;
            precios[l]= precios[l] - descuento;
            System.out.println("precios con el 10% de descuento = " + precios[l]);
        }

    }
}
