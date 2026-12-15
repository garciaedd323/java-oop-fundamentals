package com.compania;

public class Cliente extends Persona{

    private int clienteId;

    public Cliente(String nombre, String apellido, String numeroFiscal, String direccion, int clienteId) {
        super(nombre, apellido, numeroFiscal, direccion);
        this.clienteId = clienteId;
    }

    @Override
    public String toString() {
        return "Cliente{" + super.toString() + ", clienteId=" + clienteId + "}";
    }

    public int getClienteId() {
        return clienteId;
    }
}
