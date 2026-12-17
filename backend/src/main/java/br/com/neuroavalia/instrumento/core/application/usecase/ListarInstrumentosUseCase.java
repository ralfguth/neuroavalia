package br.com.neuroavalia.instrumento.core.application.usecase;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.catalogo.CatalogoInstrumentos;
import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;

public class ListarInstrumentosUseCase {

	public List<Instrumento> execute() {
		return CatalogoInstrumentos.todos();
	}
}
