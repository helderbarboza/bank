package com.piggy.bank.service;

import com.piggy.bank.model.Estatistica;
import com.piggy.bank.model.Transacao;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/** Service to handle transaction related operations. */
@Service
public class TransacaoService {
  private static final Logger log = LoggerFactory.getLogger(TransacaoService.class);

  @Value("${app.estatistica.window-seconds:60}")
  private int windowSeconds = 60;

  private final List<Transacao> transacoes = new ArrayList<>();

  /**
   * Adds a transaction to the in-memory list.
   *
   * @param transaction the transaction to add
   */
  public void add(Transacao transaction) {
    transacoes.add(transaction);
    log.info("Transacao stored: valor={}, dataHora={}",
        transaction.getValor(), transaction.getDataHora());
  }

  /**
   * Clears all stored transactions from the list.
   */
  public void clearTransacoes() {
    int size = transacoes.size();
    transacoes.clear();
    log.info("Transacoes cleared: {} transactions removed", size);
  }

  /**
   * Computes statistics for transactions within the last 60 seconds.
   *
   * @return aggregated statistics
   */
  public Estatistica getEstatistica() {
    OffsetDateTime cutoff = OffsetDateTime.now().minusSeconds(windowSeconds);

    DoubleSummaryStatistics stats = transacoes.stream()
        .filter(t -> t.getDataHora().isAfter(cutoff))
        .mapToDouble(t -> t.getValor().doubleValue())
        .summaryStatistics();

    long count = stats.getCount();
    if (count == 0) {
      log.info("Estatistica computed: 0 transactions in window");
      return new Estatistica(0, 0.0, 0.0, 0.0, 0.0);
    }

    double sum = stats.getSum();
    double min = stats.getMin();
    double max = stats.getMax();
    double avg = stats.getAverage();

    log.info("Estatistica computed: count={}, sum={}, avg={}, min={}, max={}",
        count, sum, avg, min, max);
    return new Estatistica(count, sum, avg, min, max);
  }
}
