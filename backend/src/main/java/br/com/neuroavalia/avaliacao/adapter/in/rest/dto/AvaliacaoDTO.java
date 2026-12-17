package br.com.neuroavalia.avaliacao.adapter.in.rest.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.domain.model.Aplicacao;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;

public record AvaliacaoDTO(
		UUID id,
		String identificadorPaciente,
		LocalDate dataNascimento,
		String observacoes,
		Instant criadaEm,
		Instant atualizadaEm,
		Map<String, AplicacaoDTO> aplicacoes) {

	public record AplicacaoDTO(Map<String, Integer> respostas, Instant atualizadaEm) {
	}

	public static AvaliacaoDTO de(Avaliacao a) {
		Map<String, AplicacaoDTO> aplicacoes = new LinkedHashMap<>();
		for (Aplicacao ap : a.aplicacoes()) {
			aplicacoes.put(ap.instrumentoId(), new AplicacaoDTO(ap.respostas(), ap.atualizadaEm()));
		}
		return new AvaliacaoDTO(a.id(), a.paciente().identificador(), a.paciente().dataNascimento(), a.observacoes(),
				a.criadaEm(), a.atualizadaEm(), aplicacoes);
	}
}
