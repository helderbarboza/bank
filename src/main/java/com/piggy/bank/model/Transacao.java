package com.piggy.bank.model;

import java.time.Instant;

public class Transacao {
	private Number valor;
	private Instant dataHora;

	public Number getValor() {
		return valor;
	}
	public void setValor(Number valor) {
		this.valor = valor;
	}

	public Instant getDataHora() {
		return dataHora;
	}
	public void setDataHora(Instant dataHora) {
		this.dataHora = dataHora;
	}

	public Transacao(Number valor, Instant dataHora) {
		this.valor = valor;
		this.dataHora = dataHora;
	}
}
