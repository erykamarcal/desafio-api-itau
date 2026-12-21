package br.com.itau.desafio_itau.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.time.OffsetDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void limpar() throws Exception {
        mockMvc.perform(delete("/transacao"));
    }

    private ResultActions enviar(String json) throws Exception {
        return mockMvc.perform(post("/transacao")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json));
    }

    private String dataRecente() {
        return OffsetDateTime.now().minusSeconds(5).toString();
    }

    @Test
    void deveRetornar201ParaTransacaoValida() throws Exception {
        enviar("{\"valor\": 123.45, \"dataHora\": \"" + dataRecente() + "\"}")
                .andExpect(status().isCreated());
    }

    @Test
    void deveAceitarValorZero() throws Exception {
        enviar("{\"valor\": 0, \"dataHora\": \"" + dataRecente() + "\"}")
                .andExpect(status().isCreated());
    }

    @Test
    void deveRetornar422ParaValorNegativo() throws Exception {
        enviar("{\"valor\": -1, \"dataHora\": \"" + dataRecente() + "\"}")
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void deveRetornar422ParaDataNoFuturo() throws Exception {
        String futura = OffsetDateTime.now().plusDays(1).toString();
        enviar("{\"valor\": 10, \"dataHora\": \"" + futura + "\"}")
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void deveRetornar422QuandoFaltaOValor() throws Exception {
        enviar("{\"dataHora\": \"" + dataRecente() + "\"}")
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void deveRetornar422QuandoFaltaADataHora() throws Exception {
        enviar("{\"valor\": 10}")
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void deveRetornar400ParaJsonQuebrado() throws Exception {
        enviar("{ valor: ")
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornar400ParaDataComFormatoInvalido() throws Exception {
        enviar("{\"valor\": 10, \"dataHora\": \"abc\"}")
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornar400ParaValorNaoNumerico() throws Exception {
        enviar("{\"valor\": \"abc\", \"dataHora\": \"" + dataRecente() + "\"}")
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornar200AoLimparTransacoes() throws Exception {
        mockMvc.perform(delete("/transacao"))
                .andExpect(status().isOk());
    }
}