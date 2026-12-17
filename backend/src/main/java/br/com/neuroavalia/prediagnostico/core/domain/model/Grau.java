package br.com.neuroavalia.prediagnostico.core.domain.model;

/** Força da hipótese para uma condição, em ordem crescente. */
public enum Grau {
	/** Nenhum instrumento da condição foi concluído. */
	SEM_DADOS,
	SEM_INDICIOS,
	/** Rastreio positivo ou critérios parcialmente presentes. */
	INDICIOS,
	/** Critérios clínicos ou critério psicométrico atendidos. */
	COMPATIVEL;

	public boolean peloMenos(Grau outro) {
		return compareTo(outro) >= 0;
	}
}
