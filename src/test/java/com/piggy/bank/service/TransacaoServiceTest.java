package com.piggy.bank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.piggy.bank.exception.InvalidTransactionException;
import com.piggy.bank.model.Transacao;
import java.time.OffsetDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TransacaoServiceTest {

  private TransacaoService service;

  @BeforeEach
  void setUp() {
    service = new TransacaoService();
  }

  private OffsetDateTime past() {
    return OffsetDateTime.now().minusDays(1);
  }

  @Test
  void add_withNegativeValor_shouldThrow() {
    assertThrows(InvalidTransactionException.class,
        () -> service.add(new Transacao(-50.0, past())));
  }

  @Test
  void add_withFutureDataHora_shouldThrow() {
    assertThrows(InvalidTransactionException.class,
        () -> service.add(new Transacao(100.0, OffsetDateTime.now().plusDays(1))));
  }

  @Test
  void add_withValorZero_shouldAddToStorage() {
    service.add(new Transacao(0.0, OffsetDateTime.now()));
    var stats = service.getEstatistica();
    assertEquals(1, stats.getCount());
    assertEquals(0.0, stats.getSum());
  }

  @Test
  void add_withValidTransaction_shouldAddToStorage() {
    service.add(new Transacao(100.0, OffsetDateTime.now()));
    var stats = service.getEstatistica();
    assertEquals(1, stats.getCount());
    assertEquals(100.0, stats.getSum());
  }

  @Test
  void getEstatistica_withMultipleTransactions_shouldReturnCorrectAggregates() {
    service.add(new Transacao(100.0, OffsetDateTime.now()));
    service.add(new Transacao(200.0, OffsetDateTime.now()));
    service.add(new Transacao(300.0, OffsetDateTime.now()));

    var stats = service.getEstatistica();

    assertEquals(3, stats.getCount());
    assertEquals(600.0, stats.getSum());
    assertEquals(200.0, stats.getAvg());
    assertEquals(100.0, stats.getMin());
    assertEquals(300.0, stats.getMax());
  }

  @Test
  void getEstatistica_withNoTransactions_shouldReturnZeroedAggregates() {
    var stats = service.getEstatistica();

    assertEquals(0, stats.getCount());
    assertEquals(0.0, stats.getSum());
    assertEquals(0.0, stats.getAvg());
    assertEquals(0.0, stats.getMin());
    assertEquals(0.0, stats.getMax());
  }

  @Test
  void getEstatistica_withSubsequentTransactions_shouldUpdateAggregates() {
    service.add(new Transacao(10.0, OffsetDateTime.now()));
    var stats1 = service.getEstatistica();
    
    assertEquals(1, stats1.getCount());
    assertEquals(10.0, stats1.getSum());
    assertEquals(10.0, stats1.getAvg());
    assertEquals(10.0, stats1.getMin());
    assertEquals(10.0, stats1.getMax());
    
    service.add(new Transacao(20.0, OffsetDateTime.now()));
    var stats2 = service.getEstatistica();

    assertEquals(2, stats2.getCount());
    assertEquals(30.0, stats2.getSum());
    assertEquals(15.0, stats2.getAvg());
    assertEquals(10.0, stats2.getMin());
    assertEquals(20.0, stats2.getMax());

    service.add(new Transacao(40.0, OffsetDateTime.now()));
    var stats3 = service.getEstatistica();

    assertEquals(3, stats3.getCount());
    assertEquals(70.0, stats3.getSum());
    assertEquals(23.333333333333332, stats3.getAvg());
    assertEquals(10.0, stats3.getMin());
    assertEquals(40.0, stats3.getMax());
  }

  @Test
  void clearTransacoes_withNoTransactions_shouldMakeGetEstatisticaReturnZeroedAggregates() {
    var statsBefore = service.getEstatistica();

    assertEquals(0, statsBefore.getCount());
    assertEquals(0.0, statsBefore.getSum());
    assertEquals(0.0, statsBefore.getAvg());
    assertEquals(0.0, statsBefore.getMin());
    assertEquals(0.0, statsBefore.getMax());   

    service.clearTransacoes();
    
    var statsAfter = service.getEstatistica();
    
    assertEquals(0, statsAfter.getCount());
    assertEquals(0.0, statsAfter.getSum());
    assertEquals(0.0, statsAfter.getAvg());
    assertEquals(0.0, statsAfter.getMin());
    assertEquals(0.0, statsAfter.getMax());    
  }
}
