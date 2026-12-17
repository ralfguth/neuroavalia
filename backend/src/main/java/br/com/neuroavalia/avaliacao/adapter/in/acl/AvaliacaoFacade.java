package br.com.neuroavalia.avaliacao.adapter.in.acl;

import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.application.usecase.BuscarAvaliacaoUseCase;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import jakarta.enterprise.context.ApplicationScoped;

/** Porta de entrada do contexto Avaliação para os outros contextos. */
@ApplicationScoped
public class AvaliacaoFacade {

	private final BuscarAvaliacaoUseCase buscar;

	public AvaliacaoFacade(BuscarAvaliacaoUseCase buscar) {
		this.buscar = buscar;
	}

	public Avaliacao buscar(UUID id) {
		return buscar.execute(id);
	}
}
