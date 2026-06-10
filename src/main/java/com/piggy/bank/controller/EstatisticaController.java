package com.piggy.bank.controller;

import com.piggy.bank.model.Estatistica;
import com.piggy.bank.service.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
  @Operation(summary = "Get transaction statistics",
      description = "Returns aggregated statistics for transactions created in the last 60 seconds",
      responses = {
        @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully")
      })
  @GetMapping
  public Estatistica getEstatistica() {
    return transacaoService.getEstatistica();
  }
}
