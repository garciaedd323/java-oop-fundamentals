package com.tienda.app;
import com.tienda.modelo.Producto;



public class Tienda {

    public static void main(String[] args) {

        int productoParaVenta = 3;
        int productoParaIngreso = 4;

        Producto leche = new Producto("leche", 2500,4);
        Producto huevos = new Producto("huevo", 1200,26);
        Producto arroz = new Producto("arroz", 2800,7);


        arroz.reabastecer(productoParaIngreso);

        System.out.println("total Valor Inventario leche: " + leche.calcularInventario());
        System.out.println("total Valor Inventario huevos: " + huevos.calcularInventario());
        System.out.println("total Valor Inventario arroz: " + arroz.calcularInventario());

        double valorFinal = leche.calcularInventario() + arroz.calcularInventario() + huevos.calcularInventario();

        System.out.println("valorFinal = " + valorFinal);



        if (leche.vender(productoParaVenta)){
            System.out.println("Venta exitosa. Total a cobrar $" + leche.getPrecio() * productoParaVenta);
        }else{
            System.out.println("Venta cancelada");
        }

        leche.mostrarInfo();
        huevos.mostrarInfo();
        arroz.mostrarInfo();
    }
}
