package br.com.neuroavalia.avaliacao.core.application.usecase;

import java.util.List;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;

public class ListarAvaliacoesUseCase {

	private final AvaliacaoRepository repository;

	public ListarAvaliacoesUseCase(AvaliacaoRepository repository) {
		this.repository = repository;
	}

	public List<Avaliacao> execute() {
		return repository.listar();
	}
}
