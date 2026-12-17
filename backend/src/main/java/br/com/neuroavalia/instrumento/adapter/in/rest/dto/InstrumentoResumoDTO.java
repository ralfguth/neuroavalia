package br.com.neuroavalia.instrumento.adapter.in.rest.dto;

import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;

public record InstrumentoResumoDTO(String id, String nome, String sigla, String respondente) {

	public static InstrumentoResumoDTO de(Instrumento i) {
		return new InstrumentoResumoDTO(i.id(), i.nome(), i.sigla(), i.respondente().name().toLowerCase());
	}
}
