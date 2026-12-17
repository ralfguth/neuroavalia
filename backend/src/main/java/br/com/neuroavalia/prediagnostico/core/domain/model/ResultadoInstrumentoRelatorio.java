package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.util.List;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Resultado de um instrumento como aparece no relatório. */
public record ResultadoInstrumentoRelatorio(
		String instrumentoId,
		String nome,
		String sigla,
		boolean completo,
		int respondidos,
		int total,
		Pontos pontuacao,
		List<Pontos> subescalas,
		List<Frase> interpretacoes,
		String notaTexto) {

	public record Pontos(String id, String rotulo, int pontos, int maximo) {
	}

	public record Frase(String texto, Referencia referencia) {
	}
}
