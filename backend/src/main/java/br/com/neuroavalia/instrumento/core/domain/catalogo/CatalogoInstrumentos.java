package br.com.neuroavalia.instrumento.core.domain.catalogo;

import java.util.List;
import java.util.Optional;

import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;

public final class CatalogoInstrumentos {

	private static final List<Instrumento> TODOS = List.of(
			Asrs18.INSTRUMENTO,
			Aq50.INSTRUMENTO,
			Dsm5.TDAH,
			Dsm5.TEA,
			Wechsler.INSTRUMENTO);

	private CatalogoInstrumentos() {
	}

	public static List<Instrumento> todos() {
		return TODOS;
	}

	public static Optional<Instrumento> buscar(String id) {
		return TODOS.stream().filter(i -> i.id().equals(id)).findFirst();
	}
}
