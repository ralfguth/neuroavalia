package br.com.neuroavalia.avaliacao.adapter.out.persistence.entity;

import java.util.Map;

/** Forma gravada no JSONB. A data vai como texto ISO 8601. */
public record AplicacaoJson(Map<String, Integer> respostas, String atualizadaEm) {
}
