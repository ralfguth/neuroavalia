package br.com.neuroavalia.avaliacao.adapter.out.acl;

import java.util.Map;

import br.com.neuroavalia.avaliacao.core.application.port.out.ValidadorRespostas;
import br.com.neuroavalia.instrumento.adapter.in.acl.InstrumentoFacade;
import jakarta.enterprise.context.ApplicationScoped;

/** Liga a porta de validação da Avaliação à fachada do contexto Instrumento. */
@ApplicationScoped
public class ValidadorRespostasInstrumento implements ValidadorRespostas {

	private final InstrumentoFacade instrumentos;

	public ValidadorRespostasInstrumento(InstrumentoFacade instrumentos) {
		this.instrumentos = instrumentos;
	}

	@Override
	public void validar(String instrumentoId, Map<String, Integer> respostas) {
		instrumentos.validar(instrumentoId, respostas);
	}
}
