package com.almacen;

import java.util.Date;

public class Perecedero extends Alimenticio {

    private Date fechaDeVencimiento;
    private boolean refrigeracion;

    public Perecedero(int productoId, String nombre, int inventario, double precio,
                      String nutrientes, int numeroControlSanitario,
                      Date fechaDeVencimiento, boolean refrigeracion) {
        super(productoId, nombre, inventario, precio, nutrientes, numeroControlSanitario);
        this.fechaDeVencimiento = fechaDeVencimiento;
        this.refrigeracion = refrigeracion;
    }
}
