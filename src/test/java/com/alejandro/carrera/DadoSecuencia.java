package com.alejandro.carrera;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Dado de valores controlados para los tests: devuelve los valores en el orden en que se añaden.
 * Si se le piden más valores de los que tiene, falla, para detectar tiradas de más.
 */
class DadoSecuencia implements Dado {

    private final Deque<Integer> valores = new ArrayDeque<>();

    /** Añade los valores indicados, repetidos el número de veces indicado. */
    DadoSecuencia repetir(int veces, int... valoresPorTurno) {
        for (int i = 0; i < veces; i++) {
            for (int valor : valoresPorTurno) {
                valores.addLast(valor);
            }
        }
        return this;
    }

    @Override
    public int tirar() {
        if (valores.isEmpty()) {
            throw new IllegalStateException("El dado no tiene más valores");
        }
        return valores.removeFirst();
    }

    boolean quedanValores() {
        return !valores.isEmpty();
    }
}
