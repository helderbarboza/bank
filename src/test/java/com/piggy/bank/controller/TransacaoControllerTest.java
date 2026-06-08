package com.piggy.bank.controller;

import com.piggy.bank.service.TransacaoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TransacaoControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new TransacaoController(new TransacaoService())).build();
    }

    @Test
    void create_withValidTransaction_shouldReturn201() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor\":100.0,\"dataHora\":\"2020-08-07T12:34:56.789-03:00\"}"))
                .andExpect(status().isCreated())
                .andExpect(content().string(""));
    }

    @Test
    void create_withNullValor_shouldReturn400() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"dataHora\":\"2020-08-07T12:34:56.789-03:00\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(""));
    }

    @Test
    void create_withNullDataHora_shouldReturn400() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor\":100.0}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(""));
    }

    @Test
    void create_withValorZero_shouldReturn422() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor\":0,\"dataHora\":\"2020-08-07T12:34:56.789-03:00\"}"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(content().string(""));
    }

    @Test
    void create_withNegativeValor_shouldReturn422() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor\":-50.0,\"dataHora\":\"2020-08-07T12:34:56.789-03:00\"}"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(content().string(""));
    }

    @Test
    void create_withFutureDataHora_shouldReturn422() throws Exception {
        mockMvc.perform(post("/transacao")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"valor\":100.0,\"dataHora\":\"2030-01-15T14:30:00Z\"}"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(content().string(""));
    }
}
