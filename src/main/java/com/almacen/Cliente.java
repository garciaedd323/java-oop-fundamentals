package com.almacen;

public class Cliente extends Persona {

    private int clienteId;
    private double carteraDisponible;

    public Cliente(String nombre, String apellido, int clienteId, double carteraDisponible) {
        super(nombre, apellido);
        this.clienteId = clienteId;
        this.carteraDisponible = carteraDisponible;
    }

    public double getCarteraDisponible() { return carteraDisponible; }
    public void setCarteraDisponible(double carteraDisponible) { this.carteraDisponible = carteraDisponible; }
}


