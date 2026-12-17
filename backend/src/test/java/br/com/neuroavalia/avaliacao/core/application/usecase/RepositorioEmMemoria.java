package br.com.neuroavalia.avaliacao.core.application.usecase;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;

/** Dublê da porta de saída para testar os casos de uso sem banco. */
class RepositorioEmMemoria implements AvaliacaoRepository {

	final Map<UUID, Avaliacao> dados = new LinkedHashMap<>();

	@Override
	public Avaliacao salvar(Avaliacao avaliacao) {
		dados.put(avaliacao.id(), avaliacao);
		return avaliacao;
	}

	@Override
	public Optional<Avaliacao> buscar(UUID id) {
		return Optional.ofNullable(dados.get(id));
	}

	@Override
	public List<Avaliacao> listar() {
		return new ArrayList<>(dados.values());
	}

	@Override
	public void remover(UUID id) {
		dados.remove(id);
	}
}
