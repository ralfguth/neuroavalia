package br.com.neuroavalia.instrumento.adapter.wiring;

import br.com.neuroavalia.instrumento.core.application.usecase.BuscarInstrumentoUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.CorrigirInstrumentoUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.ListarInstrumentosUseCase;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;

/** Wiring CDI para instanciar os casos de uso do contexto Instrumento sem anotar o core. */
@Singleton
public class InstrumentoUseCaseWiring {

	@Produces
	@Singleton
	public ListarInstrumentosUseCase listarInstrumentosUseCase() {
		return new ListarInstrumentosUseCase();
	}

	@Produces
	@Singleton
	public BuscarInstrumentoUseCase buscarInstrumentoUseCase() {
		return new BuscarInstrumentoUseCase();
	}

	@Produces
	@Singleton
	public CorrigirInstrumentoUseCase corrigirInstrumentoUseCase(BuscarInstrumentoUseCase buscar) {
		return new CorrigirInstrumentoUseCase(buscar);
	}
}
