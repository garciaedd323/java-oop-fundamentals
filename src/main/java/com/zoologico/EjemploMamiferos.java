package com.zoologico;

public class EjemploMamiferos {

    public static void main(String[] args) {

        Mamifero[] mamiferos = new Mamifero[5];

        Mamifero leon = new Leon("planicie", 0.3f, 2.5f, 5.2f, "lonitusgravierus",
                3.1f, 15, 17, 2.5f);

        Mamifero tigre = new Tigre("planicie", 0.3f, 2.5f, 5.2f, "tigresaurusNalgonus",
                3.1f, 15, "bengala");

        Mamifero guepardo = new Guepardo("planicie", 0.3f, 2.5f, 5.2f, "rapipisratus",
                3.1f, 15);

        Mamifero lobo = new Lobo("montañas", 0.3f, 2.5f, 5.2f, "rapipisratus", "gris",
        2.3f, 13, "wuardo");

        Mamifero perro = new Perro("ciudad", 0.3f, 2.5f, 5.2f, "rapipisratus", "gris",
                2.3f, 23);

        mamiferos[0] = leon;
        mamiferos[1] = tigre;
        mamiferos[2] = guepardo;
        mamiferos[3] = lobo;
        mamiferos[4] = perro;

        for(Mamifero animal: mamiferos){

            System.out.println(" el animal " + animal + " y sus descripciones es: " + animal.getHabitat() +
                    " nombre científico es: " + animal.getNombreCientifico());
        }

        System.out.println(leon.comer());
        System.out.println(leon.comunicarse());

    }
}
