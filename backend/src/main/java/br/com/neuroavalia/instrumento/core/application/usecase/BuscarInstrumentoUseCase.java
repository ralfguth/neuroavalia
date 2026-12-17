package br.com.neuroavalia.instrumento.core.application.usecase;

import br.com.neuroavalia.instrumento.core.domain.catalogo.CatalogoInstrumentos;
import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;
import br.com.neuroavalia.shared.core.domain.exception.NaoEncontradoException;

public class BuscarInstrumentoUseCase implements UseCase<String, Instrumento> {

	@Override
	public Instrumento execute(String id) {
		return CatalogoInstrumentos.buscar(id)
				.orElseThrow(() -> new NaoEncontradoException("Instrumento " + id + " não encontrado."));
	}
}
