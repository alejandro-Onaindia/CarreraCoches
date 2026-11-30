package com.alejandro.carrera;

import java.util.Random;

public class DadoAleatorio implements Dado {

    public static final int MINIMO = 1;
    public static final int MAXIMO = 5;

    private final Random random = new Random();

    @Override
    public int tirar() {
        return random.nextInt(MINIMO, MAXIMO + 1);
    }
}
