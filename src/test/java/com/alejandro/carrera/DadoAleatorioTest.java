package com.alejandro.carrera;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

class DadoAleatorioTest {

    private static final int TIRADAS = 1000;

    private final Dado dado = new DadoAleatorio();

    @Test
    void siempreDevuelveUnValorEntre1y5() {
        for (int i = 0; i < TIRADAS; i++) {
            int valor = dado.tirar();

            assertTrue(valor >= 1 && valor <= 5, "Valor fuera de rango: " + valor);
        }
    }

    @Test
    void puedeDevolverTodosLosValoresDe1a5() {
        Set<Integer> valores = new HashSet<>();

        for (int i = 0; i < TIRADAS; i++) {
            valores.add(dado.tirar());
        }

        assertEquals(Set.of(1, 2, 3, 4, 5), valores);
    }
}
