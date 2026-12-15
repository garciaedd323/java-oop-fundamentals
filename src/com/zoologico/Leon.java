package com.zoologico;

public class Leon extends Felino{

    private Integer numManada;
    private Float potenciaRugidoDecibel;

    public Leon(String habitat, Float altura, Float largo, Float peso,
                String nombreCientifico, Float tamanoGarras, Integer velocidad,
                Integer numManada, Float potenciaRugidoDecibel) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
        this.numManada = numManada;
        this.potenciaRugidoDecibel = potenciaRugidoDecibel;
    }


    @Override
    public String comer() {
        return "El león come cada vez que su cuerpo tiene indices bajos de energía, asi es que " +numManada+
                " individuos se reparten la tareas para cazar";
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
        return "La " +potenciaRugidoDecibel+ " en potencia puede apreciarse a 3km de la llanura indicando la jerarquía" +
                "que tiene en la cadena alimenticia";
    }
}
