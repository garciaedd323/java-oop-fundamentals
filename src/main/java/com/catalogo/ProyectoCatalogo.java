package com.catalogo;

import java.util.Date;
import java.util.GregorianCalendar;

public class ProyectoCatalogo {

    public static void main(String[] args) {

        Date fecha = new GregorianCalendar(2020, 2, 15).getTime();

        IProducto[] productos = new IProducto[6];

        productos[0] = new IPhone(2500, "apple", "17 pro", "Negro");
        productos[1] = new TvLcd(3500, "Samsung", 68);
        productos[2] = new TvLcd(2000, "Hyundai", 40);
        productos[3] = new Comics(250, fecha,"bruce lee", "spiderman: to new day","Marvel","Spiderman");
        productos[4] = new IPhone(5600, "Apple", "18 Pro max terminator pechi peludo", "negro");
        productos[5] = new Libro(1200, fecha, "lupita ngong", "el almacenero", "tiempo");

        for (IProducto producto: productos){
            System.out.println("el producto " + producto + " tiene un valor de venta de: $" +producto.getPrecioVenta()+ " ya que su valor inicial" +
                    " es de $ " + producto.getPrecio());
        }



    }
}
