package com.alejandro.carrera;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CarreraController.class)
class CarreraControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Sustituye al DadoAleatorio por un dado falso, para que el resultado sea predecible.
    @MockitoBean
    private Dado dado;

    @Test
    void devuelveLaCarreraCompletaEnJson() throws Exception {
        // Los tres coches avanzan siempre 5 m: llegan a la vez en el turno 20.
        when(dado.tirar()).thenReturn(5);

        mockMvc.perform(get("/api/carrera"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                // Posiciones de cada turno
                .andExpect(jsonPath("$.turnos.length()").value(20))
                .andExpect(jsonPath("$.turnos[0].numero").value(1))
                .andExpect(jsonPath("$.turnos[0].posiciones.Verde").value(5))
                .andExpect(jsonPath("$.turnos[0].posiciones.Azul").value(5))
                .andExpect(jsonPath("$.turnos[0].posiciones.Rojo").value(5))
                .andExpect(jsonPath("$.turnos[19].posiciones.Rojo").value(100))
                // Clasificación final
                .andExpect(jsonPath("$.clasificacion.length()").value(3))
                .andExpect(jsonPath("$.clasificacion[0].posicion").value(1))
                .andExpect(jsonPath("$.clasificacion[0].nombre").value("Verde"))
                .andExpect(jsonPath("$.clasificacion[0].tiempo").value(6.0))
                .andExpect(jsonPath("$.clasificacion[2].posicion").value(1))
                .andExpect(jsonPath("$.clasificacion[2].nombre").value("Rojo"));
    }
}
