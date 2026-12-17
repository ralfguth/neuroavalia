package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record DadosAvaliacao(
		UUID avaliacaoId,
		String identificadorPaciente,
		LocalDate dataNascimento,
		List<ResultadoInstrumentoRelatorio> resultados,
		Achados achados) {
}
