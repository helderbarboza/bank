package com.piggy.bank.controller;

import com.piggy.bank.model.Transacao;
import com.piggy.bank.service.TransacaoService;
import jakarta.validation.Valid;
import java.util.List;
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
  @PostMapping
  public ResponseEntity<Void> create(@Valid @RequestBody Transacao transacao) {
    transacaoService.add(transacao);
    return ResponseEntity.status(HttpStatus.CREATED).build();
  }

  /**
   * Clear all transactions.
   *
   * @return {@code 200 OK}
   */
  @DeleteMapping
  public ResponseEntity<List<Transacao>> clear() {
    this.transacaoService.clearTransacoes();
    return ResponseEntity.status(HttpStatus.OK).build();
  }
}
