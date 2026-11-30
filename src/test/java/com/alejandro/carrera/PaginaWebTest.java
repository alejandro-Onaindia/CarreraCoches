package com.alejandro.carrera;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CarreraController.class)
class PaginaWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Dado dado;

    @Test
    void laRaizMuestraLaPagina() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("index.html"));
    }

    @Test
    void laPaginaTieneLosTresCochesYElBotonPlay() throws Exception {
        mockMvc.perform(get("/index.html"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("data-nombre=\"Verde\"")))
                .andExpect(content().string(containsString("data-nombre=\"Azul\"")))
                .andExpect(content().string(containsString("data-nombre=\"Rojo\"")))
                .andExpect(content().string(containsString("id=\"play\"")))
                .andExpect(content().string(containsString("app.js")));
    }

    @Test
    void sirveElJavaScriptYElCss() throws Exception {
        mockMvc.perform(get("/app.js")).andExpect(status().isOk());
        mockMvc.perform(get("/styles.css")).andExpect(status().isOk());
    }
}
