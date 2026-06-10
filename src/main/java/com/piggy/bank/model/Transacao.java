package com.piggy.bank.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

/** A bank transaction. */
public class Transacao {
  @Schema(description = "Transaction amount", example = "123.45")
  @NotNull(message = "valor must not be null")
  @DecimalMin(value = "0.00", message = "valor must be greater or equal than 0")
  private BigDecimal valor;

  @Schema(description = "Transaction timestamp", example = "2026-06-09T14:30:00Z")
  @NotNull(message = "dataHora must not be null")
  @PastOrPresent(message = "dataHora must not be in the future")
  private OffsetDateTime dataHora;

  public BigDecimal getValor() {
    return valor;
  }

  public void setValor(BigDecimal valor) {
    this.valor = valor;
  }

  public OffsetDateTime getDataHora() {
    return dataHora;
  }

  public void setDataHora(OffsetDateTime dataHora) {
    this.dataHora = dataHora;
  }

  /**
   * Creates a new transaction.
   *
   * @param valor the transaction amount
   * @param dataHora the transaction timestamp
   */
  public Transacao(BigDecimal valor, OffsetDateTime dataHora) {
    this.valor = valor;
    this.dataHora = dataHora;
  }
}
