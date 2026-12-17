package br.com.neuroavalia.instrumento.adapter.in.acl;

import java.util.Map;

import br.com.neuroavalia.instrumento.core.application.usecase.BuscarInstrumentoUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.CorrigirInstrumentoUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.input.CorrigirInstrumento;
import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoInstrumento;
import jakarta.enterprise.context.ApplicationScoped;

/** Porta de entrada do contexto Instrumento para os outros contextos. */
@ApplicationScoped
public class InstrumentoFacade {

	private final BuscarInstrumentoUseCase buscar;
	private final CorrigirInstrumentoUseCase corrigir;

	public InstrumentoFacade(BuscarInstrumentoUseCase buscar, CorrigirInstrumentoUseCase corrigir) {
		this.buscar = buscar;
		this.corrigir = corrigir;
	}

	public void validar(String instrumentoId, Map<String, Integer> respostas) {
		Instrumento instrumento = buscar.execute(instrumentoId);
		instrumento.validar(respostas);
	}

	public ResultadoInstrumento corrigir(String instrumentoId, Map<String, Integer> respostas) {
		return corrigir.execute(new CorrigirInstrumento(instrumentoId, respostas));
	}

	public Instrumento buscar(String instrumentoId) {
		return buscar.execute(instrumentoId);
	}
}
