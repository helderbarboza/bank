package com.piggy.bank.model;

import java.time.OffsetDateTime;

/** A bank transaction. */
public class Transacao {
  private Number valor;
  private OffsetDateTime dataHora;

  public Number getValor() {
    return valor;
  }

  public void setValor(Number valor) {
    this.valor = valor;
  }

  public OffsetDateTime getDataHora() {
    return dataHora;
  }

  public void setDataHora(OffsetDateTime dataHora) {
    this.dataHora = dataHora;
  }

  public Transacao(Number valor, OffsetDateTime dataHora) {
    this.valor = valor;
    this.dataHora = dataHora;
  }
}
