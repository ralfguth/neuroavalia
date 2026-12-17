package br.com.neuroavalia.avaliacao.core.application.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;

public interface AvaliacaoRepository {

	Avaliacao salvar(Avaliacao avaliacao);

	Optional<Avaliacao> buscar(UUID id);

	List<Avaliacao> listar();

	void remover(UUID id);
}
