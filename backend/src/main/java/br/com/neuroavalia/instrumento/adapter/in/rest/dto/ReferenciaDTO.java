package br.com.neuroavalia.instrumento.adapter.in.rest.dto;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

public record ReferenciaDTO(String codigo, String citacao) {

	public static ReferenciaDTO de(Referencia r) {
		return r == null ? null : new ReferenciaDTO(r.name(), r.citacao());
	}
}
