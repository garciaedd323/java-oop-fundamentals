package com.almacen;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Almacen almacen = new Almacen("Mayorista Central", "Calle 10 #5-20");

        Vendedor ana = new Vendedor("Ana", "Pérez", 1, "Mostrador");
        Vendedor luis = new Vendedor("Luis", "Gómez", 2, "Ruta");
        almacen.agregarVendedor(ana);
        almacen.agregarVendedor(luis);

        Producto arroz = new NoPerecedero(1, "Arroz", 100, 3500, "Carbohidratos", 1234, 12);
        Producto cloro = new Limpieza(2, "Cloro", 50, 8000, "Desinfectante", "Clorox", "Bidón 4L");
        almacen.agregarProducto(arroz);
        almacen.agregarProducto(cloro);

        Cliente juan = new Cliente("Juan", "Ruiz", 1, 500000);

        Venta venta = new Venta(new Date(), ana, juan);
        venta.agregarDetalle(new DetalleVenta(arroz, 20));
        venta.agregarDetalle(new DetalleVenta(cloro, 5));

        System.out.println("Total: " + venta.calcularTotal());          // 110000.0
        System.out.println("Ventas de Ana: " + ana.cantidadVenta());    // 1
    }
}
