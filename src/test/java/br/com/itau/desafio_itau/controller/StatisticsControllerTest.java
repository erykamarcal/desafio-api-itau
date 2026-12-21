package br.com.itau.desafio_itau.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StatisticsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void limpar() throws Exception {
        mockMvc.perform(delete("/transacao"));
    }

    private void enviarTransacao(double valor, OffsetDateTime dataHora) throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor\": " + valor + ", \"dataHora\": \"" + dataHora + "\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void deveRetornarEstatisticasZeradasQuandoNaoHaTransacoes() throws Exception {
        mockMvc.perform(get("/estatistica"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0))
                .andExpect(jsonPath("$.sum").value(0.0))
                .andExpect(jsonPath("$.avg").value(0.0))
                .andExpect(jsonPath("$.min").value(0.0))
                .andExpect(jsonPath("$.max").value(0.0));
    }

    @Test
    void deveRetornarEstatisticasDasTransacoesEnviadas() throws Exception {
        enviarTransacao(10.0, OffsetDateTime.now().minusSeconds(5));
        enviarTransacao(20.0, OffsetDateTime.now().minusSeconds(5));

        mockMvc.perform(get("/estatistica"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(2))
                .andExpect(jsonPath("$.sum").value(30.0))
                .andExpect(jsonPath("$.avg").value(15.0))
                .andExpect(jsonPath("$.min").value(10.0))
                .andExpect(jsonPath("$.max").value(20.0));
    }

    @Test
    void deveIgnorarTransacoesAntigas() throws Exception {
        enviarTransacao(10.0, OffsetDateTime.now().minusSeconds(5));
        enviarTransacao(999.0, OffsetDateTime.now().minusMinutes(5));
        mockMvc.perform(get("/estatistica"))
                .andExpect(jsonPath("$.count").value(1))
                .andExpect(jsonPath("$.sum").value(10.0));
    }

    @Test
    void deveZerarEstatisticasDepoisDeLimpar() throws Exception {
        enviarTransacao(10.0, OffsetDateTime.now().minusSeconds(5));

        mockMvc.perform(delete("/transacao"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/estatistica"))
                .andExpect(jsonPath("$.count").value(0));
    }
}