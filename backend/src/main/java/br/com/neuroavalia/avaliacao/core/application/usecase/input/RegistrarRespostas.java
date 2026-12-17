package br.com.neuroavalia.avaliacao.core.application.usecase.input;

import java.util.Map;
import java.util.UUID;

public record RegistrarRespostas(UUID avaliacaoId, String instrumentoId, Map<String, Integer> respostas) {
}
