package com.piggy.bank.service;

import com.piggy.bank.model.Transacao;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/** Service to handle transaction related operations. */
@Service
public class TransacaoService {
  private final List<Transacao> transacoes = new ArrayList<>();

  public void add(Transacao transaction) {
    transacoes.add(transaction);
  }
  
  public List<Transacao> getTransacoes() {
    return new ArrayList<>(transacoes);
  }
}
