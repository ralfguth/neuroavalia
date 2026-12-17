package br.com.neuroavalia.instrumento.core.domain.model;

public record ResultadoAq(ResultadoCorrecao resumo, int pontos, FaixaAq faixa) implements ResultadoInstrumento {
}
