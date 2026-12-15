package com.almacen;

public class DetalleVenta {

    private int cantidad;
    private double subtotal;
    private Producto producto;   // refiere a 1 producto

    public DetalleVenta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.subtotal = producto.getPrecio() * cantidad;
    }

    public double getSubtotal() { return subtotal; }
}
