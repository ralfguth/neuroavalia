package br.com.neuroavalia.avaliacao.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.adapter.out.persistence.entity.AvaliacaoEntity;
import br.com.neuroavalia.avaliacao.adapter.out.persistence.mapper.AvaliacaoPersistenceMapper;
import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AvaliacaoRepositoryPanache implements AvaliacaoRepository, PanacheRepositoryBase<AvaliacaoEntity, UUID> {

	@Override
	@Transactional
	public Avaliacao salvar(Avaliacao avaliacao) {
		AvaliacaoEntity entity = findByIdOptional(avaliacao.id()).orElseGet(AvaliacaoEntity::new);
		AvaliacaoPersistenceMapper.copiar(avaliacao, entity);
		persist(entity);
		return avaliacao;
	}

	@Override
	@Transactional
	public Optional<Avaliacao> buscar(UUID id) {
		return findByIdOptional(id).map(AvaliacaoPersistenceMapper::paraDominio);
	}

	@Override
	@Transactional
	public List<Avaliacao> listar() {
		return listAll(Sort.descending("atualizadaEm")).stream().map(AvaliacaoPersistenceMapper::paraDominio).toList();
	}

	@Override
	@Transactional
	public void remover(UUID id) {
		deleteById(id);
	}
}
