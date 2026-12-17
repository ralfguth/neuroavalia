package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.time.Instant;

public record Relatorio(DadosAvaliacao dados, PreDiagnostico prediagnostico, String aviso, Instant geradoEm) {
}
