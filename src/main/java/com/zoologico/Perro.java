package com.zoologico;

public class Perro extends Canino{

    private Integer fuerzaMordida;

    public Perro(String habitat, Float altura, Float largo, Float peso,
                 String nombreCientifico, String color, Float tamanoColmillos, Integer fuerzaMordida) {
        super(habitat, altura, largo, peso, nombreCientifico, color, tamanoColmillos);
        this.fuerzaMordida = fuerzaMordida;
    }


    @Override
    public String comer() {
        return "la comer y al morder la fuerza de mordida puede ser de " + fuerzaMordida;
    }

    @Override
    public String dormir() {
        return "";
    }

    @Override
    public String correr() {
        return "";
    }

    @Override
    public String comunicarse() {
        return "";
    }
}
