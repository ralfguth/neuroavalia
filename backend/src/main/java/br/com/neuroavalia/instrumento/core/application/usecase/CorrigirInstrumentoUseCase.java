package br.com.neuroavalia.instrumento.core.application.usecase;

import br.com.neuroavalia.instrumento.core.application.usecase.input.CorrigirInstrumento;
import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoInstrumento;
import br.com.neuroavalia.instrumento.core.domain.service.Corretores;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;
import br.com.neuroavalia.shared.core.domain.exception.NaoEncontradoException;

public class CorrigirInstrumentoUseCase implements UseCase<CorrigirInstrumento, ResultadoInstrumento> {

	private final BuscarInstrumentoUseCase buscarInstrumento;

	public CorrigirInstrumentoUseCase(BuscarInstrumentoUseCase buscarInstrumento) {
		this.buscarInstrumento = buscarInstrumento;
	}

	@Override
	public ResultadoInstrumento execute(CorrigirInstrumento input) {
		Instrumento instrumento = buscarInstrumento.execute(input.instrumentoId());
		instrumento.validar(input.respostas());
		return Corretores.para(instrumento.id())
				.orElseThrow(() -> new NaoEncontradoException("Sem corretor para " + instrumento.id() + "."))
				.corrigir(input.respostas());
	}
}
