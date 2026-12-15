package com.almacen;
import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Persona {

    private int vendedorId;
    private String tipoVendedor;
    private List<Venta> ventas = new ArrayList<>();   // realiza 0..*

    public Vendedor(String nombre, String apellido, int vendedorId, String tipoVendedor) {
        super(nombre, apellido);
        this.vendedorId = vendedorId;
        this.tipoVendedor = tipoVendedor;
    }

    public void registrarVenta(Venta venta) {
        ventas.add(venta);
    }

    // Cantidad de ventas realizadas
    public int cantidadVenta() {
        return ventas.size();
    }
}
