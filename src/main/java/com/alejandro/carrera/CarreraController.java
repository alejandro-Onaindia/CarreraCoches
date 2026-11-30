package com.alejandro.carrera;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarreraController {

    private final Dado dado;

    public CarreraController(Dado dado) {
        this.dado = dado;
    }

    @GetMapping("/api/carrera")
    public CarreraRespuesta jugarCarrera() {
        Carrera carrera = new Carrera(dado);
        carrera.jugar();
        return new CarreraRespuesta(carrera.getTurnos(), carrera.getClasificacion());
    }
}
