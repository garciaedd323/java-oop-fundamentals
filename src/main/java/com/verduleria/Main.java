package com.verduleria;

public class Main {

    public static void main(String[] args) {

        Producto lacteosUno = new Lacteo("leche", 2300, 3,25);
        Producto lacteosDos = new Lacteo("yogurt", 1200, 6,56);
        Producto frutaUno = new Fruta(5, "amarilla", "banano",1900);
        Producto frutasDos = new Fruta(6, "anaranjado","naranja", 4000);
        Producto limpiezaUno = new Limpieza("detergente", 8500, "tensoactivos", 1.5);
        Producto limpiezaDos = new Limpieza("cloro", 3200, "hipoclorito de sodio", 1.0);
        Producto noPerecibleUno = new NoPerecible("arroz", 4200, 500, 360);
        Producto noPerecibleDos = new NoPerecible("atún", 6800, 170, 190);

        Producto[] listaDeProductos = new Producto[8];
        listaDeProductos[0] = lacteosUno;
        listaDeProductos[1] = lacteosDos;
        listaDeProductos[2] = frutaUno;
        listaDeProductos[3] = frutasDos;
        listaDeProductos[4] = limpiezaUno;
        listaDeProductos[5] = limpiezaDos;
        listaDeProductos[6] = noPerecibleUno;
        listaDeProductos[7] = noPerecibleDos;

        int i;
        for (i = 0; i < listaDeProductos.length; i++){
            System.out.println("producto: " + listaDeProductos[i].getNombre() +
                    " con precio: $" + listaDeProductos[i].getPrecio());
            if(listaDeProductos[i] instanceof Lacteo l){
                System.out.println(" la cantidad es: " + l.getCantidad() +  " y proteínas " + l.getProteinas());
            } else if (listaDeProductos[i] instanceof Fruta f) {
                System.out.println(" el peso es: " + f.getPeso() + " y color " + f.getColor());
            } else if (listaDeProductos[i] instanceof Limpieza lim) {
                System.out.println(" los componentes son: " + lim.getComponentes() + " y litros " + lim.getLitros());
            } else if (listaDeProductos[i] instanceof NoPerecible np) {
                System.out.println(" el contenido es: " + np.getContenido() + " y calorías " + np.getCalorias());
            }
        }








    }
}
