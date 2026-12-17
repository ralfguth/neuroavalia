package br.com.neuroavalia.avaliacao.core.application.usecase;

import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;

public class RemoverAvaliacaoUseCase implements UseCase<UUID, Void> {

	private final BuscarAvaliacaoUseCase buscar;
	private final AvaliacaoRepository repository;

	public RemoverAvaliacaoUseCase(BuscarAvaliacaoUseCase buscar, AvaliacaoRepository repository) {
		this.buscar = buscar;
		this.repository = repository;
	}

	@Override
	public Void execute(UUID id) {
		buscar.execute(id);
		repository.remover(id);
		return null;
	}
}
