package br.com.neuroavalia.instrumento.adapter.in.rest.dto;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.model.CampoEscore;
import br.com.neuroavalia.instrumento.core.domain.model.EntradaEscores;
import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;
import br.com.neuroavalia.instrumento.core.domain.model.Item;
import br.com.neuroavalia.instrumento.core.domain.model.OpcaoResposta;
import br.com.neuroavalia.instrumento.core.domain.model.Questionario;
import br.com.neuroavalia.instrumento.core.domain.model.Secao;

/** Representação REST de um instrumento. O campo tipo diz se é questionário ou entrada de escores. */
public record InstrumentoDTO(
		String id,
		String tipo,
		String nome,
		String sigla,
		String respondente,
		String instrucoes,
		List<OpcaoResposta> opcoes,
		List<Item> itens,
		List<Secao> secoes,
		List<CampoEscore> campos,
		List<ReferenciaDTO> referencias,
		String notaTexto) {

	public static InstrumentoDTO de(Instrumento instrumento) {
		List<ReferenciaDTO> refs = instrumento.referencias().stream().map(ReferenciaDTO::de).toList();
		return switch (instrumento) {
			case Questionario q -> new InstrumentoDTO(q.id(), "questionario", q.nome(), q.sigla(),
					q.respondente().name().toLowerCase(), q.instrucoes(), q.opcoes(), q.itens(), q.secoes(), null,
					refs, q.notaTexto());
			case EntradaEscores e -> new InstrumentoDTO(e.id(), "escores", e.nome(), e.sigla(),
					e.respondente().name().toLowerCase(), e.instrucoes(), null, null, null, e.campos(), refs,
					e.notaTexto());
		};
	}
}
