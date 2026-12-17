package br.com.neuroavalia.prediagnostico.core.domain.model;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

public record Evidencia(String instrumento, String texto, Referencia referencia) {
}
