package com.almacen;

import java.util.ArrayList;
import java.util.List;

public class Almacen {

    private String nombre;
    private String direccion;
    private List<Vendedor> vendedores = new ArrayList<>();  // emplea 2
    private List<Producto> productos = new ArrayList<>();   // vende 0..*

    public Almacen(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void agregarVendedor(Vendedor v) {
        if (vendedores.size() < 2) {
            vendedores.add(v);
        } else {
            System.out.println("El almacén ya tiene 2 vendedores.");
        }
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }
}
