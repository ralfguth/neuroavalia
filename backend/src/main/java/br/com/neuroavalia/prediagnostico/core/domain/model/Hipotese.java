package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.util.List;

public record Hipotese(Condicao condicao, Grau grau, List<Evidencia> evidencias) {
}
