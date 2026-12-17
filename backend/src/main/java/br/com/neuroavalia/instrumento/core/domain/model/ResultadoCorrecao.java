package br.com.neuroavalia.instrumento.core.domain.model;

import java.util.List;

/** Resumo comum a todos os instrumentos, usado na interface e no relatório. */
public record ResultadoCorrecao(
		String instrumentoId,
		boolean completo,
		int respondidos,
		int total,
		Pontuacao pontuacao,
		List<Subescala> subescalas,
		List<Interpretacao> interpretacoes) {
}
