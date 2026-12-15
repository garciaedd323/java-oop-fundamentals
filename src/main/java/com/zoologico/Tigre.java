package com.zoologico;

public class Tigre extends Felino{


    private String especieTigre;

    public Tigre(String habitat, Float altura, Float largo, Float peso, String nombreCientifico,
                 Float tamanoGarras, Integer velocidad, String especieTigre) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
        this.especieTigre = especieTigre;
    }


    @Override
    public String comer() {
        return "";
    }

    @Override
    public String dormir() {
        return "los tigres duermen de 12 a 15 horas siendo la raza " +especieTigre+ "la mas dormilona";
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
