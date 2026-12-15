package com.almacen;

public class Limpieza extends Producto {

    private String clasificacion;
    private String marca;
    private String presentacion;

    public Limpieza(int productoId, String nombre, int inventario, double precio,
                    String clasificacion, String marca, String presentacion) {
        super(productoId, nombre, inventario, precio);
        this.clasificacion = clasificacion;
        this.marca = marca;
        this.presentacion = presentacion;
    }
}
