package br.com.neuroavalia.avaliacao.core.application.usecase;

import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;
import br.com.neuroavalia.shared.core.domain.exception.NaoEncontradoException;

public class BuscarAvaliacaoUseCase implements UseCase<UUID, Avaliacao> {

	private final AvaliacaoRepository repository;

	public BuscarAvaliacaoUseCase(AvaliacaoRepository repository) {
		this.repository = repository;
	}

	@Override
	public Avaliacao execute(UUID id) {
		return repository.buscar(id)
				.orElseThrow(() -> new NaoEncontradoException("Avaliação " + id + " não encontrada."));
	}
}
