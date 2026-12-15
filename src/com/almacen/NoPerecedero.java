package com.almacen;

public class NoPerecedero extends Alimenticio {

    private int duracionMeses;

    public NoPerecedero(int productoId, String nombre, int inventario, double precio,
                        String nutrientes, int numeroControlSanitario, int duracionMeses) {
        super(productoId, nombre, inventario, precio, nutrientes, numeroControlSanitario);
        this.duracionMeses = duracionMeses;
    }
}
