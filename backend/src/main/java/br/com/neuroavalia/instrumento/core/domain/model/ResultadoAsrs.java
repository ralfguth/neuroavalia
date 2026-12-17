package br.com.neuroavalia.instrumento.core.domain.model;

/**
 * @param parteAPositiva  4 ou mais itens da Parte A na faixa sombreada; null se a Parte A estiver incompleta
 */
public record ResultadoAsrs(
		ResultadoCorrecao resumo,
		Boolean parteAPositiva,
		int sombreadosParteA,
		int sombreadosDesatencao,
		int sombreadosHiperatividade) implements ResultadoInstrumento {
}
