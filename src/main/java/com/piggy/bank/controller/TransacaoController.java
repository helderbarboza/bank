package com.piggy.bank.controller;

import com.piggy.bank.model.Transacao;
import com.piggy.bank.service.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for transaction operations. */
@RestController
@RequestMapping("/transacao")
public class TransacaoController {
  private static final Logger log = LoggerFactory.getLogger(TransacaoController.class);

  private final TransacaoService transacaoService;

  /**
   * Constructs a new TransacaoController with the given service.
   *
   * @param transacaoService the transaction service
   */
  public TransacaoController(TransacaoService transacaoService) {
    this.transacaoService = transacaoService;
  }

  /**
   * Creates a new transaction.
   *
   * @param transacao the transaction to create
   * @return {@code 201 Created} if successful,
   *         {@code 422 Unprocessable Content} if validation fails
   */
  @Operation(summary = "Create a new transaction",
      responses = {
        @ApiResponse(responseCode = "201", description = "Transaction created"),
        @ApiResponse(responseCode = "400", description = "Request body is missing or unreadable"),
        @ApiResponse(responseCode = "422", description = "Validation error")
      })
  @PostMapping
  public ResponseEntity<Void> create(@Valid @RequestBody Transacao transacao) {
    transacaoService.add(transacao);
    log.info("Transacao created: valor={}, dataHora={}",
        transacao.getValor(), transacao.getDataHora());
    return ResponseEntity.status(HttpStatus.CREATED).build();
  }

  /**
   * Clear all transactions.
   *
   * @return {@code 200 OK}
   */
  @Operation(summary = "Delete all transactions",
      responses = {
        @ApiResponse(responseCode = "200", description = "All transactions cleared")
      })
  @DeleteMapping
  public ResponseEntity<List<Transacao>> clear() {
    this.transacaoService.clearTransacoes();
    log.info("All transacoes cleared");
    return ResponseEntity.status(HttpStatus.OK).build();
  }
}
