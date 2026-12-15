package com.zoologico;

public class Lobo extends Canino{

    private Integer numCamada;
    private String especieLobo;

    public Lobo(String habitat, Float altura, Float largo, Float peso,
                String nombreCientifico, String color, Float tamanoColmillos,
                Integer numCamada, String especieLobo) {
        super(habitat, altura, largo, peso, nombreCientifico, color, tamanoColmillos);
        this.numCamada = numCamada;
        this.especieLobo = especieLobo;
    }

    @Override
    public String comer() {
        return "";
    }

    @Override
    public String dormir() {
        return "";
    }

    @Override
    public String correr() {
        return "Normalmente las camadas se reparten en grupos de " + numCamada + " y varia según la especie de lobo, siendo" +
                "esta " + especieLobo;
    }

    @Override
    public String comunicarse() {
        return "";
    }
}
