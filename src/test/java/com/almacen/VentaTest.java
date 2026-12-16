package com.almacen;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VentaTest {

    private Vendedor vendedor;
    private Venta venta;

    @BeforeEach
    void setUp() {
        vendedor = new Vendedor("Edward", "Garcia", 23, "maquinaria");
        Cliente gael = new Cliente("Gaelonius", "Garcia", 20, 3000000);
        venta = new Venta(new Date(), vendedor, gael);
    }

    @Test
    @DisplayName("calcularTotal suma los subtotales de todos los detalles")
    void calcularTotalSumaSubtotalesTodoLosDetalles() {

        Producto panela = new Producto(3, "panela trebol", 23, 1800);
        Producto azucar = new Producto(32, "morena azucar", 15, 2400);

        venta.agregarDetalle(new DetalleVenta(panela, 12)); //21.600
        venta.agregarDetalle(new DetalleVenta(azucar, 3));  //7.200


        assertEquals(28800, venta.calcularTotal(), 0.001);

    }

    @Test
    @DisplayName("una venta sin detalles tiene total 0")
    void ventaSinDetalles() {

        assertEquals(0, venta.calcularTotal(), 0.001);
    }

    @Test
    @DisplayName("crear una venta la registra en el vendedor")
    void registroDeLaVentaDelVendedor() {

        assertEquals(1, vendedor.cantidadVenta());

    }


}
