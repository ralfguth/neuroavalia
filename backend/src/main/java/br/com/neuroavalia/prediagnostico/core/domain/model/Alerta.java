package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.util.List;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

public record Alerta(TipoAlerta tipo, String texto, List<Referencia> referencias) {
}
