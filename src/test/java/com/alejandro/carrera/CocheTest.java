package com.alejandro.carrera;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CocheTest {

    @ParameterizedTest
    @ValueSource(strings = {"Verde", "Azul", "Rojo"})
    void seCreaConSuNombre(String nombre) {
        Coche coche = new Coche(nombre);

        assertEquals(nombre, coche.getNombre());
    }

    @Test
    void unCocheNuevoEstaEnCeroYNoHaLlegado() {
        Coche coche = new Coche("Verde");

        assertEquals(0, coche.getPosicion());
        assertFalse(coche.haLlegado());
    }

    @Test
    void avanzaLosMetrosIndicados() {
        Coche coche = new Coche("Azul");

        coche.avanzar(3);
        coche.avanzar(5);

        assertEquals(8, coche.getPosicion());
        assertFalse(coche.haLlegado());
    }

    @Test
    void alAlcanzarExactamenteLaMetaSeQuedaEn100YHaLlegado() {
        Coche coche = new Coche("Rojo");

        coche.avanzar(97);
        coche.avanzar(3);

        assertEquals(100, coche.getPosicion());
        assertTrue(coche.haLlegado());
    }

    @Test
    void alSuperarLaMetaSeQuedaEn100YHaLlegado() {
        Coche coche = new Coche("Rojo");

        coche.avanzar(98);
        coche.avanzar(5);

        assertEquals(100, coche.getPosicion());
        assertTrue(coche.haLlegado());
    }

    @Test
    void justoAntesDeLaMetaNoHaLlegado() {
        Coche coche = new Coche("Verde");

        coche.avanzar(99);

        assertEquals(99, coche.getPosicion());
        assertFalse(coche.haLlegado());
    }
}
