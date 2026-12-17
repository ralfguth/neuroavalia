package br.com.neuroavalia.instrumento.core.domain.model;

/**
 * @param discrepancia maior índice de raciocínio (ICV, IOP) menos menor índice de eficiência (IMO, IVP)
 */
public record ResultadoWechsler(
		ResultadoCorrecao resumo,
		Integer qit,
		Integer icv,
		Integer iop,
		Integer imo,
		Integer ivp,
		Integer gai,
		ClassificacaoAh classificacaoAh,
		Integer discrepancia,
		boolean discrepanciaSignificativa) implements ResultadoInstrumento {
}
