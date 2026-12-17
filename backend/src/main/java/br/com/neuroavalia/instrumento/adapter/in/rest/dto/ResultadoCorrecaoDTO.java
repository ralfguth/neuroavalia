package br.com.neuroavalia.instrumento.adapter.in.rest.dto;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.model.Pontuacao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;

public record ResultadoCorrecaoDTO(
		String instrumentoId,
		boolean completo,
		int respondidos,
		int total,
		Pontuacao pontuacao,
		List<Subescala> subescalas,
		List<InterpretacaoDTO> interpretacoes) {

	public record InterpretacaoDTO(String texto, ReferenciaDTO referencia) {
	}

	public static ResultadoCorrecaoDTO de(ResultadoCorrecao r) {
		return new ResultadoCorrecaoDTO(r.instrumentoId(), r.completo(), r.respondidos(), r.total(), r.pontuacao(),
				r.subescalas(),
				r.interpretacoes().stream()
						.map(i -> new InterpretacaoDTO(i.texto(), ReferenciaDTO.de(i.referencia()))).toList());
	}
}
