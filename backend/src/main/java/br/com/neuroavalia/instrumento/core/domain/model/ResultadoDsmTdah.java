package br.com.neuroavalia.instrumento.core.domain.model;

/**
 * @param sintomasSuficientes 5 ou mais sintomas em pelo menos um domínio (adultos)
 * @param apresentacao        definida apenas quando os sintomas são suficientes
 */
public record ResultadoDsmTdah(
		ResultadoCorrecao resumo,
		int desatencao,
		int hiperatividade,
		boolean sintomasSuficientes,
		boolean criteriosBaEAtendidos,
		boolean atendido,
		ApresentacaoTdah apresentacao) implements ResultadoInstrumento {
}
