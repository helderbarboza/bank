package com.piggy.bank.controller;

import com.piggy.bank.model.Estatistica;
import com.piggy.bank.service.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for transaction statistics. */
@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {
  private static final Logger log = LoggerFactory.getLogger(EstatisticaController.class);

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
    Estatistica stats = transacaoService.getEstatistica();
    log.info("Estatistica requested: count={}, sum={}, avg={}, min={}, max={}",
        stats.getCount(), stats.getSum(), stats.getAvg(), stats.getMin(), stats.getMax());
    return stats;
  }
}
