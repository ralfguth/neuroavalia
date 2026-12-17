package br.com.neuroavalia.instrumento.core.domain.model;

public enum FaixaAq {
	/** Abaixo de 26. */
	ABAIXO_DO_CORTE,
	/** 26 a 31: ponto de corte em amostra clínica (Woodbury-Smith et al., 2005). */
	RASTREIO_POSITIVO,
	/** 32 ou mais (Baron-Cohen et al., 2001). */
	ELEVADO
}
