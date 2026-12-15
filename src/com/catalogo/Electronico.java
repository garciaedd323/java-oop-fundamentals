package com.catalogo;

public  abstract class Electronico extends Producto implements  IElectronico {

    private String fabricante;


    public Electronico(int precio, String fabricante) {
        super(precio);
        this.fabricante = fabricante;
    }

    @Override
    public String toString() {
        return  super.toString() +
                " fabricante='" + fabricante + '\'' +
                ';';
    }

    @Override
    public String getFabricante() {
        return fabricante;
    }
}
