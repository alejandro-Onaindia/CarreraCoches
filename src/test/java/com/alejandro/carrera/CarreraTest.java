package com.alejandro.carrera;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class CarreraTest {

    /*
     * Orden de tiradas en cada turno: Verde, Azul y Rojo (solo los que aún no han llegado).
     *
     * Sin empates:
     *   Verde avanza 5 por turno -> llega en el turno 20.
     *   Azul avanza 4 por turno  -> llega en el turno 25.
     *   Rojo avanza 3 por turno  -> 99 m en el turno 33, llega en el turno 34.
     */
    private DadoSecuencia dadoSinEmpates() {
        return new DadoSecuencia()
                .repetir(20, 5, 4, 3)   // turnos 1-20: tiran los tres
                .repetir(5, 4, 3)       // turnos 21-25: Verde ya ha llegado
                .repetir(9, 3);         // turnos 26-34: solo queda Rojo
    }

    @Test
    void laCarreraTerminaCuandoLosTresCochesHanLlegado() {
        Carrera carrera = new Carrera(dadoSinEmpates());

        carrera.jugar();

        assertTrue(carrera.haTerminado());
        Turno ultimo = carrera.getTurnos().getLast();
        assertEquals(34, ultimo.numero());
        assertEquals(Map.of("Verde", 100, "Azul", 100, "Rojo", 100), ultimo.posiciones());
    }

    @Test
    void enCadaTurnoSoloTiranLosCochesQueNoHanLlegado() {
        DadoSecuencia dado = dadoSinEmpates();
        Carrera carrera = new Carrera(dado);

        carrera.jugar();

        // Si un coche que ya ha llegado tirase, la secuencia se desordenaría o se agotaría antes.
        assertFalse(dado.quedanValores());
    }

    @Test
    void guardaLasPosicionesDeCadaTurno() {
        Carrera carrera = new Carrera(dadoSinEmpates());

        carrera.jugar();

        List<Turno> turnos = carrera.getTurnos();
        assertEquals(34, turnos.size());
        assertEquals(new Turno(1, Map.of("Verde", 5, "Azul", 4, "Rojo", 3)), turnos.get(0));
        assertEquals(new Turno(21, Map.of("Verde", 100, "Azul", 84, "Rojo", 63)), turnos.get(20));
    }

    @Test
    void clasificacionSinEmpates() {
        Carrera carrera = new Carrera(dadoSinEmpates());

        carrera.jugar();

        assertEquals(List.of(
                new ResultadoCoche(1, "Verde", 20, 6.0),
                new ResultadoCoche(2, "Azul", 25, 7.5),
                new ResultadoCoche(3, "Rojo", 34, 10.2)
        ), carrera.getClasificacion());
        assertEquals(List.of("Verde"), carrera.getGanadores());
    }

    @Test
    void empateEnElPrimerPuestoHaceGanadoresATodosLosEmpatados() {
        // Verde y Azul avanzan 5 (llegan en el turno 20); Rojo avanza 4 (llega en el turno 25).
        Carrera carrera = new Carrera(new DadoSecuencia()
                .repetir(20, 5, 5, 4)
                .repetir(5, 4));

        carrera.jugar();

        assertEquals(List.of(
                new ResultadoCoche(1, "Verde", 20, 6.0),
                new ResultadoCoche(1, "Azul", 20, 6.0),
                new ResultadoCoche(3, "Rojo", 25, 7.5)
        ), carrera.getClasificacion());
        assertEquals(List.of("Verde", "Azul"), carrera.getGanadores());
    }

    @Test
    void empateEnElSegundoPuestoCompartenPosicion() {
        // Verde avanza 5 (turno 20); Azul y Rojo avanzan 4 (turno 25).
        Carrera carrera = new Carrera(new DadoSecuencia()
                .repetir(20, 5, 4, 4)
                .repetir(5, 4, 4));

        carrera.jugar();

        assertEquals(List.of(
                new ResultadoCoche(1, "Verde", 20, 6.0),
                new ResultadoCoche(2, "Azul", 25, 7.5),
                new ResultadoCoche(2, "Rojo", 25, 7.5)
        ), carrera.getClasificacion());
        assertEquals(List.of("Verde"), carrera.getGanadores());
    }

    @Test
    void siLosTresLleganALaVezTodosSonGanadores() {
        Carrera carrera = new Carrera(new DadoSecuencia().repetir(20, 5, 5, 5));

        carrera.jugar();

        assertEquals(List.of(
                new ResultadoCoche(1, "Verde", 20, 6.0),
                new ResultadoCoche(1, "Azul", 20, 6.0),
                new ResultadoCoche(1, "Rojo", 20, 6.0)
        ), carrera.getClasificacion());
        assertEquals(List.of("Verde", "Azul", "Rojo"), carrera.getGanadores());
    }

    @Test
    void unCocheQueLlegaEnElTurno35TardaDiezSegundosYMedio() {
        assertEquals(10.5, Carrera.calcularTiempo(35));
    }

    @Test
    void noHayClasificacionAntesDeJugar() {
        Carrera carrera = new Carrera(new DadoSecuencia());

        assertThrows(IllegalStateException.class, carrera::getClasificacion);
    }
}
