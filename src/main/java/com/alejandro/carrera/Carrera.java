package com.alejandro.carrera;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Carrera {

    public static final List<String> NOMBRES = List.of("Verde", "Azul", "Rojo");

    private static final int DECIMAS_POR_TURNO = 3;

    private final Dado dado;
    private final List<Coche> coches = new ArrayList<>();
    private final Map<Coche, Integer> turnoDeLlegada = new HashMap<>();
    private final List<Turno> turnos = new ArrayList<>();
    private int turnoActual = 0;

    public Carrera(Dado dado) {
        this.dado = dado;
        for (String nombre : NOMBRES) {
            coches.add(new Coche(nombre));
        }
    }

    public void jugar() {
        while (!haTerminado()) {
            jugarTurno();
        }
    }

    private void jugarTurno() {
        turnoActual++;
        Map<String, Integer> posiciones = new LinkedHashMap<>();

        for (Coche coche : coches) {
            if (!coche.haLlegado()) {
                coche.avanzar(dado.tirar());
                if (coche.haLlegado()) {
                    turnoDeLlegada.put(coche, turnoActual);
                }
            }
            posiciones.put(coche.getNombre(), coche.getPosicion());
        }

        turnos.add(new Turno(turnoActual, Collections.unmodifiableMap(posiciones)));
    }

    public boolean haTerminado() {
        return coches.stream().allMatch(Coche::haLlegado);
    }

    public List<Turno> getTurnos() {
        return List.copyOf(turnos);
    }

    public List<ResultadoCoche> getClasificacion() {
        if (!haTerminado()) {
            throw new IllegalStateException("La carrera todavía no ha terminado");
        }

        List<Coche> ordenados = new ArrayList<>(coches);
        ordenados.sort(Comparator.comparingInt(turnoDeLlegada::get));

        List<ResultadoCoche> clasificacion = new ArrayList<>();
        for (int i = 0; i < ordenados.size(); i++) {
            Coche coche = ordenados.get(i);
            int turno = turnoDeLlegada.get(coche);

            int posicion = i + 1;
            if (i > 0) {
                ResultadoCoche anterior = clasificacion.get(i - 1);
                if (anterior.turnoLlegada() == turno) {
                    posicion = anterior.posicion();
                }
            }

            clasificacion.add(new ResultadoCoche(posicion, coche.getNombre(), turno, calcularTiempo(turno)));
        }
        return clasificacion;
    }

    public List<String> getGanadores() {
        return getClasificacion().stream()
                .filter(resultado -> resultado.posicion() == 1)
                .map(ResultadoCoche::nombre)
                .toList();
    }

    static double calcularTiempo(int turno) {
        return turno * DECIMAS_POR_TURNO / 10.0;
    }
}
