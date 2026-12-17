package br.com.neuroavalia.instrumento.core.domain.model;

/**
 * @param nucleoAtendido A1 a A3 presentes e pelo menos 2 de B1 a B4
 * @param atendido       núcleo atendido e C, D e E presentes
 */
public record ResultadoDsmTea(
		ResultadoCorrecao resumo,
		int criteriosA,
		int criteriosB,
		boolean criteriosCaEAtendidos,
		boolean nucleoAtendido,
		boolean atendido) implements ResultadoInstrumento {
}
