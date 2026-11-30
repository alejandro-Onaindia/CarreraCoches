package com.alejandro.carrera;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracionCarrera {

    @Bean
    public Dado dado() {
        return new DadoAleatorio();
    }
}
