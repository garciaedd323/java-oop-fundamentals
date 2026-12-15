package com.almacen;

public class Producto {

    private int productoId;
    private String nombre;
    private int inventario;
    private double precio;

    public Producto(int productoId, String nombre, int inventario, double precio) {
        this.productoId = productoId;
        this.nombre = nombre;
        this.inventario = inventario;
        this.precio = precio;
    }

    // Valor total del inventario de este producto
    public double precioInventario() {
        return precio * inventario;
    }

    public double getPrecio() { return precio; }
    public int getInventario() { return inventario; }
    public void setInventario(int inventario) { this.inventario = inventario; }
    public String getNombre() { return nombre; }
}
