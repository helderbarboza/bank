package com.piggy.bank.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.piggy.bank.exception.GlobalExceptionHandler;
import com.piggy.bank.service.TransacaoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class TransacaoControllerTest {

  private MockMvc mockMvc;

  @BeforeEach
  void setUp() {
    mockMvc = MockMvcBuilders.standaloneSetup(new TransacaoController(new TransacaoService()))
        .setControllerAdvice(new GlobalExceptionHandler())
        .build();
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
  void create_withNullValor_shouldReturn422() throws Exception {
    mockMvc.perform(post("/transacao")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"dataHora\":\"2020-08-07T12:34:56.789-03:00\"}"))
        .andExpect(status().isUnprocessableContent())
        .andExpect(jsonPath("$.status").value(422))
        .andExpect(jsonPath("$.title").value("Validation Error"))
        .andExpect(jsonPath("$.detail").value("valor must not be null"));
  }

  @Test
  void create_withNullDataHora_shouldReturn422() throws Exception {
    mockMvc.perform(post("/transacao")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"valor\":100.0}"))
        .andExpect(status().isUnprocessableContent())
        .andExpect(jsonPath("$.status").value(422))
        .andExpect(jsonPath("$.title").value("Validation Error"))
        .andExpect(jsonPath("$.detail").value("dataHora must not be null"));
  }

  @Test
  void create_withNegativeValor_shouldReturn422() throws Exception {
    mockMvc.perform(post("/transacao")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"valor\":-50.0,\"dataHora\":\"2020-08-07T12:34:56.789-03:00\"}"))
        .andExpect(status().isUnprocessableContent())
        .andExpect(jsonPath("$.status").value(422))
        .andExpect(jsonPath("$.title").value("Validation Error"))
        .andExpect(jsonPath("$.detail").value("valor must be greater or equal than 0"));
  }

  @Test
  void create_withFutureDataHora_shouldReturn422() throws Exception {
    mockMvc.perform(post("/transacao")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"valor\":100.0,\"dataHora\":\"2030-01-15T14:30:00Z\"}"))
        .andExpect(status().isUnprocessableContent())
        .andExpect(jsonPath("$.status").value(422))
        .andExpect(jsonPath("$.title").value("Validation Error"))
        .andExpect(jsonPath("$.detail").value("dataHora must not be in the future"));
  }

  @Test
  void create_withoutBody_shouldReturn400() throws Exception {
    mockMvc.perform(post("/transacao")
        .contentType(MediaType.APPLICATION_JSON)
        .content(""))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.status").value(400))
        .andExpect(jsonPath("$.title").value("Bad request"))
        .andExpect(jsonPath("$.detail").value("Request body is missing or unreadable"));
  }

  @Test
  void clear_shouldReturn200() throws Exception {
    mockMvc.perform(delete("/transacao"))
        .andExpect(status().isOk())
        .andExpect(content().string(""));
  }
}
