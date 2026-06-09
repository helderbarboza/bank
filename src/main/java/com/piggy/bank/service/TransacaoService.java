package com.piggy.bank.service;

import com.piggy.bank.exception.InvalidTransactionException;
import com.piggy.bank.model.Estatistica;
import com.piggy.bank.model.Transacao;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import org.springframework.stereotype.Service;

/** Service to handle transaction related operations. */
@Service
public class TransacaoService {
  private final List<Transacao> transacoes = new ArrayList<>();

  /**
   * Validates and adds a transaction to the in-memory list.
   *
   * @param transaction the transaction to add
   * @throws InvalidTransactionException if valor <= 0 or dataHora is in the future
   */
  public void add(Transacao transaction) {
    if (!(transaction.getValor().doubleValue() >= 0)) {
      throw new InvalidTransactionException("valor must be greater or equal than 0");
    }
    if (transaction.getDataHora().isAfter(OffsetDateTime.now())) {
      throw new InvalidTransactionException("dataHora must not be in the future");
    }
    transacoes.add(transaction);
  }

  /**
   * Clears all stored transactions from the list.
   */
  public void clearTransacoes() {
    transacoes.clear();
  }

  /**
   * Computes statistics for transactions within the last 60 seconds.
   *
   * @return aggregated statistics
   */
  public Estatistica getEstatistica() {
    OffsetDateTime cutoff = OffsetDateTime.now().minusSeconds(60);

    DoubleSummaryStatistics stats = transacoes.stream()
        .filter(t -> t.getDataHora().isAfter(cutoff))
        .mapToDouble(t -> t.getValor().doubleValue())
        .summaryStatistics();

    long count = stats.getCount();
    if (count == 0) {
      return new Estatistica(0, 0.0, 0.0, 0.0, 0.0);
    }

    double sum = stats.getSum();
    double min = stats.getMin();
    double max = stats.getMax();
    double avg = stats.getAverage();

    return new Estatistica(count, sum, avg, min, max);
  }
}
