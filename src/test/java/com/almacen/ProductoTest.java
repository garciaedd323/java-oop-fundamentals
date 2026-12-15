package com.almacen;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductoTest {

    @Test
    void precioInventarioMultiplicaPrecioPorInventario() {

        Producto frijoles = new Producto(23, "calima", 25,3400);

        double inventarioTotal = frijoles.precioInventario();

        double esperado = 85000;

        assertEquals(esperado, inventarioTotal, 0.001);

    }

    @Test
    void precioInventarioCeroInventario() {

        Producto frijoles = new Producto(23, "calima", 0,3400);

        double inventarioTotal = frijoles.precioInventario();

        double esperado = 0;

        assertEquals(esperado, inventarioTotal, 0.001);

    }

}
