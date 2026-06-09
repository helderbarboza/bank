package com.piggy.bank.service;

import com.piggy.bank.model.Transacao;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/** Service to handle transaction related operations. */
@Service
public class TransacaoService {
  private final List<Transacao> transacoes = new ArrayList<>();

  /**
   * Adds a transaction to the in-memory list.
   *
   * @param transaction the transaction to add
   */
  public void add(Transacao transaction) {
    transacoes.add(transaction);
  }

  /**
   * Clears all stored transactions from the list.
   */
  public void clearTransacoes() {
    transacoes.clear();
  }
}
