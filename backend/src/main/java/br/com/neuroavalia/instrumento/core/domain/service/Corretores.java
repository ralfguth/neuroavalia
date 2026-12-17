package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.List;
import java.util.Optional;

public final class Corretores {

	private static final List<Corretor> TODOS = List.of(
			new CorretorAsrs18(),
			new CorretorAq50(),
			new CorretorDsm5Tdah(),
			new CorretorDsm5Tea(),
			new CorretorWechsler());

	private Corretores() {
	}

	public static Optional<Corretor> para(String instrumentoId) {
		return TODOS.stream().filter(c -> c.instrumentoId().equals(instrumentoId)).findFirst();
	}
}
