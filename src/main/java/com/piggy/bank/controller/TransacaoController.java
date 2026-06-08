package com.piggy.bank.controller;

import org.springframework.web.bind.annotation.*;

import com.piggy.bank.model.Transacao;
import com.piggy.bank.service.TransacaoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {
	private final TransacaoService transacaoService;

	public TransacaoController(TransacaoService transacaoService) {
		this.transacaoService = transacaoService;
	}

	@PostMapping
	public ResponseEntity<Void> create(@RequestBody Transacao transacao) {
		if (transacao.getValor() == null || transacao.getDataHora() == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}

		if (transacao.getValor().doubleValue() <= 0
				|| transacao.getDataHora().isAfter(OffsetDateTime.now())) {
			return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).build();
		}

		transacaoService.add(transacao);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
}
