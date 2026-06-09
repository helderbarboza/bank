package com.piggy.bank.controller;

import com.piggy.bank.model.Estatistica;
import com.piggy.bank.service.TransacaoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for transaction statistics. */
@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {
  private final TransacaoService transacaoService;

  /**
   * Constructs a new EstatisticaController with the given service.
   *
   * @param transacaoService the transaction service
   */
  public EstatisticaController(TransacaoService transacaoService) {
    this.transacaoService = transacaoService;
  }

  /**
   * Returns statistics for transactions within the last 60 seconds.
   *
   * @return aggregated statistics with count, sum, avg, min, max
   */
  @GetMapping
  public Estatistica getEstatistica() {
    return transacaoService.getEstatistica();
  }
}
