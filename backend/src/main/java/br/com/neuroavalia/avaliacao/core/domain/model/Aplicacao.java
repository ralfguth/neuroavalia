package br.com.neuroavalia.avaliacao.core.domain.model;

import java.time.Instant;
import java.util.Map;

/** Aplicação de um instrumento dentro de uma avaliação. */
public record Aplicacao(String instrumentoId, Map<String, Integer> respostas, Instant atualizadaEm) {

	public Aplicacao {
		respostas = Map.copyOf(respostas);
	}
}
