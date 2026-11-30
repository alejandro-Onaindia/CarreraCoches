package com.alejandro.carrera;

/**
 * Una fila de la clasificación: puesto, coche, turno en que llegó y tiempo en segundos.
 */
public record ResultadoCoche(int posicion, String nombre, int turnoLlegada, double tiempo) {
}
