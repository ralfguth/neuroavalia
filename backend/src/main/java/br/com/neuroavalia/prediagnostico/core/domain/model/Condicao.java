package br.com.neuroavalia.prediagnostico.core.domain.model;

public enum Condicao {
	TDAH("TDAH"), TEA("TEA"), AH("Altas habilidades");

	private final String rotulo;

	Condicao(String rotulo) {
		this.rotulo = rotulo;
	}

	public String rotulo() {
		return rotulo;
	}
}
