package com.alejandro.carrera;

import java.util.Map;

/**
 * Foto de la carrera al final de un turno: la posición en metros de cada coche.
 */
public record Turno(int numero, Map<String, Integer> posiciones) {
}
