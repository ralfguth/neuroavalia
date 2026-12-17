package br.com.neuroavalia.instrumento.core.application.usecase.input;

import java.util.Map;

public record CorrigirInstrumento(String instrumentoId, Map<String, Integer> respostas) {
}
