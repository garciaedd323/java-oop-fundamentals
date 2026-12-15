package com.catalogo;

public class TvLcd extends Electronico{

    private int pulgada;

    public TvLcd(int precio, String fabricante, int pulgada) {
        super(precio, fabricante);
        this.pulgada = pulgada;
    }

    public int getPulgada() {
        return pulgada;
    }

    @Override
    public String toString() {
        return  super.toString() +
                " pulgada=" + pulgada +
                ';';
    }

    @Override
    public double getPrecioVenta() {
        return (getPrecio() * 0.45) + getPrecio();
    }
}
