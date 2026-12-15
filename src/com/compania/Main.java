package com.compania;

public class Main {

    public static void main(String[] args) {

        Gerente g = new Gerente("Ana", "López", "20-12345678-9", "Calle 10 #5-20",
                3000000, 101, 50000000);
        g.aumentarRemuneracion(10);
        System.out.println(g);
    }
}
