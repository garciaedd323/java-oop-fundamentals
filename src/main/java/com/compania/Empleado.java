package com.compania;

public class Empleado extends Persona{

    private double remuneracion;
    private  int empleadoId;

    public Empleado(String nombre, String apellido, String numeroFiscal, String direccion, double remuneracion, int empleadoId) {
        super(nombre, apellido, numeroFiscal, direccion);
        this.remuneracion = remuneracion;
        this.empleadoId = empleadoId;
    }

    @Override
    public String toString() {
        return super.toString() +
                "remuneracion=" + remuneracion +
                ", empleadoId=" + empleadoId +
                '}';
    }

    public double getRemuneracion() {
        return remuneracion;
    }

    public int getEmpleadoId() {
        return empleadoId;
    }

    public double aumentarRemuneracion(int porcentaje){
        double incrementoRemuneracion = remuneracion *= porcentaje;
         remuneracion = remuneracion + incrementoRemuneracion;
         return remuneracion;

    }
}
