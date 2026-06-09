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

  @Test
  void add_withNegativeValor_shouldThrow() {
    assertThrows(InvalidTransactionException.class,
        () -> service.add(new Transacao(-50.0, OffsetDateTime.now())));
  }

  @Test
  void add_withFutureDataHora_shouldThrow() {
    assertThrows(InvalidTransactionException.class,
        () -> service.add(new Transacao(100.0, OffsetDateTime.now().plusDays(1))));
  }

  @Test
  void add_withValorZero_shouldBeAccepted() {
    service.add(new Transacao(0.0, OffsetDateTime.now()));
    var stats = service.getEstatistica();

    assertEquals(1, stats.getCount());
    assertEquals(0.0, stats.getSum());
  }

  @Test
  void add_withValidTransaction_shouldBeStored() {
    service.add(new Transacao(100.0, OffsetDateTime.now()));
    var stats = service.getEstatistica();

    assertEquals(1, stats.getCount());
    assertEquals(100.0, stats.getSum());
  }

  @Test
  void getEstatistica_withMultipleTransactions_shouldReturnFullAggregates() {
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
  void getEstatistica_withOldTransactions_shouldExcludeThem() {
    service.add(new Transacao(100.0, OffsetDateTime.now()));
    var statsBefore = service.getEstatistica();

    assertEquals(1, statsBefore.getCount());

    service.add(new Transacao(200.0, OffsetDateTime.now().minusDays(1)));
    var statsAfter = service.getEstatistica();

    assertEquals(1, statsAfter.getCount());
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
  void getEstatistica_withSequentialAdditions_shouldUpdateAggregates() {
    service.add(new Transacao(10.0, OffsetDateTime.now()));
    var stats1 = service.getEstatistica();

    assertEquals(1, stats1.getCount());

    service.add(new Transacao(20.0, OffsetDateTime.now()));
    var stats2 = service.getEstatistica();

    assertEquals(2, stats2.getCount());

    service.add(new Transacao(40.0, OffsetDateTime.now()));
    var stats3 = service.getEstatistica();

    assertEquals(3, stats3.getCount());
  }

  @Test
  void clearTransacoes_withNoTransactions_shouldBeIdempotent() {
    var statsBefore = service.getEstatistica();

    assertEquals(0, statsBefore.getCount());

    service.clearTransacoes();
    var statsAfter = service.getEstatistica();

    assertEquals(0, statsAfter.getCount());
  }

  @Test
  void clearTransacoes_shouldResetStateAndAllowNewTransactions() {
    service.add(new Transacao(10.0, OffsetDateTime.now()));
    var stats1 = service.getEstatistica();

    assertEquals(1, stats1.getCount());
    assertEquals(10.0, stats1.getSum());

    service.clearTransacoes();
    var stats2 = service.getEstatistica();

    assertEquals(0, stats2.getCount());
    assertEquals(0.0, stats2.getSum());

    service.add(new Transacao(5.0, OffsetDateTime.now()));
    var stats3 = service.getEstatistica();

    assertEquals(1, stats3.getCount());
    assertEquals(5.0, stats3.getSum());
  }
}
