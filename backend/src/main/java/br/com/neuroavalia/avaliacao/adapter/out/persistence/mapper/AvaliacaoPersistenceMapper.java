package br.com.neuroavalia.avaliacao.adapter.out.persistence.mapper;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.Map;

import br.com.neuroavalia.avaliacao.adapter.out.persistence.entity.AplicacaoJson;
import br.com.neuroavalia.avaliacao.adapter.out.persistence.entity.AvaliacaoEntity;
import br.com.neuroavalia.avaliacao.core.domain.model.Aplicacao;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import br.com.neuroavalia.avaliacao.core.domain.model.Paciente;

public final class AvaliacaoPersistenceMapper {

	private AvaliacaoPersistenceMapper() {
	}

	public static void copiar(Avaliacao origem, AvaliacaoEntity destino) {
		destino.id = origem.id();
		destino.identificadorPaciente = origem.paciente().identificador();
		destino.dataNascimento = origem.paciente().dataNascimento();
		destino.observacoes = origem.observacoes();
		destino.criadaEm = origem.criadaEm().atOffset(ZoneOffset.UTC);
		destino.atualizadaEm = origem.atualizadaEm().atOffset(ZoneOffset.UTC);
		Map<String, AplicacaoJson> aplicacoes = new HashMap<>();
		for (Aplicacao a : origem.aplicacoes()) {
			aplicacoes.put(a.instrumentoId(), new AplicacaoJson(a.respostas(), a.atualizadaEm().toString()));
		}
		destino.aplicacoes = aplicacoes;
	}

	public static Avaliacao paraDominio(AvaliacaoEntity e) {
		return new Avaliacao(
				e.id,
				new Paciente(e.identificadorPaciente, e.dataNascimento),
				e.observacoes,
				e.criadaEm.toInstant(),
				e.atualizadaEm.toInstant(),
				e.aplicacoes.entrySet().stream()
						.map(a -> new Aplicacao(a.getKey(), a.getValue().respostas(),
								Instant.parse(a.getValue().atualizadaEm())))
						.toList());
	}
}
