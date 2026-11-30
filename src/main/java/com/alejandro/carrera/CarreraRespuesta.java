package com.alejandro.carrera;

import java.util.List;

/**
 * Lo que devuelve la API: las posiciones de cada turno y la clasificación final.
 */
public record CarreraRespuesta(List<Turno> turnos, List<ResultadoCoche> clasificacion) {
}
