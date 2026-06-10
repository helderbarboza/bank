package com.piggy.bank.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.piggy.bank.model.Transacao;
import com.piggy.bank.service.TransacaoService;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class EstatisticaControllerTest {

  private MockMvc mockMvc;
  private TransacaoService transacaoService;

  @BeforeEach
  void setUp() {
    transacaoService = new TransacaoService();
    mockMvc = MockMvcBuilders.standaloneSetup(new EstatisticaController(transacaoService))
        .build();
  }

  @Test
  void getEstatistica_withNoTransactions_shouldReturnZeroedValues() throws Exception {
    mockMvc.perform(get("/estatistica"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.count").value(0))
        .andExpect(jsonPath("$.sum").value(0.0))
        .andExpect(jsonPath("$.avg").value(0.0))
        .andExpect(jsonPath("$.min").value(0.0))
        .andExpect(jsonPath("$.max").value(0.0));
  }

  @Test
  void getEstatistica_withTransactions_shouldReturnAggregates() throws Exception {
    transacaoService.add(new Transacao(BigDecimal.valueOf(100.0), OffsetDateTime.now()));
    transacaoService.add(new Transacao(BigDecimal.valueOf(200.0), OffsetDateTime.now()));
    transacaoService.add(new Transacao(BigDecimal.valueOf(300.0), OffsetDateTime.now()));

    mockMvc.perform(get("/estatistica"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.count").value(3))
        .andExpect(jsonPath("$.sum").value(600.0))
        .andExpect(jsonPath("$.avg").value(200.0))
        .andExpect(jsonPath("$.min").value(100.0))
        .andExpect(jsonPath("$.max").value(300.0));
  }

  @Test
  void getEstatistica_withClear_shouldReturnZeroedValues() throws Exception {
    transacaoService.add(new Transacao(BigDecimal.valueOf(100.0), OffsetDateTime.now()));
    transacaoService.clearTransacoes();

    mockMvc.perform(get("/estatistica"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.count").value(0))
        .andExpect(jsonPath("$.sum").value(0.0))
        .andExpect(jsonPath("$.avg").value(0.0))
        .andExpect(jsonPath("$.min").value(0.0))
        .andExpect(jsonPath("$.max").value(0.0));
  }
}
