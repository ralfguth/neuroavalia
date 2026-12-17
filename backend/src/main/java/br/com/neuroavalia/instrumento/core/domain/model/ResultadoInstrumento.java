package br.com.neuroavalia.instrumento.core.domain.model;

/** Resultado tipado de um instrumento. Os indicadores só valem quando resumo().completo() é verdadeiro. */
public sealed interface ResultadoInstrumento
		permits ResultadoAsrs, ResultadoAq, ResultadoDsmTdah, ResultadoDsmTea, ResultadoWechsler {

	ResultadoCorrecao resumo();
}
