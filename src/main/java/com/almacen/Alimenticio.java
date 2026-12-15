package com.almacen;

public class Alimenticio extends Producto {

    private String nutrientes;
    private int numeroControlSanitario;

    public Alimenticio(int productoId, String nombre, int inventario, double precio,
                       String nutrientes, int numeroControlSanitario) {
        super(productoId, nombre, inventario, precio);
        this.nutrientes = nutrientes;
        this.numeroControlSanitario = numeroControlSanitario;
    }
}
