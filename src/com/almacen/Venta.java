package com.almacen;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Venta {

    private Date fecha;
    private double total;
    private Vendedor vendedor;                              // lo realiza 1 vendedor
    private Cliente cliente;                                // lo compra 1 cliente
    private List<DetalleVenta> detalles = new ArrayList<>(); // contiene 1..*

    public Venta(Date fecha, Vendedor vendedor, Cliente cliente) {
        this.fecha = fecha;
        this.vendedor = vendedor;
        this.cliente = cliente;
        vendedor.registrarVenta(this);
    }

    public void agregarDetalle(DetalleVenta detalle) {
        detalles.add(detalle);
    }

    public double calcularTotal() {
        total = 0;
        for (DetalleVenta d : detalles) {
            total += d.getSubtotal();
        }
        return total;
    }
}
