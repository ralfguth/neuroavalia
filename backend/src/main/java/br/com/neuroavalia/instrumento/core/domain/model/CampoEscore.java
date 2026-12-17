package br.com.neuroavalia.instrumento.core.domain.model;

public record CampoEscore(String id, String rotulo, int min, int max, boolean obrigatorio, String ajuda) {
}
