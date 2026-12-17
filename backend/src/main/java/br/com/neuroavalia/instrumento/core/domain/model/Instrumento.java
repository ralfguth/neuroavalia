package br.com.neuroavalia.instrumento.core.domain.model;

import java.util.List;
import java.util.Map;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/**
 * Instrumento padronizado. As respostas chegam como mapa de chave para valor:
 * número do item, no questionário, ou id do campo, na entrada de escores.
 */
public sealed interface Instrumento permits Questionario, EntradaEscores {

	String id();

	String nome();

	String sigla();

	Respondente respondente();

	String instrucoes();

	List<Referencia> referencias();

	/** Situação do texto dos itens: omitido por licença, versão validada etc. */
	String notaTexto();

	/** Lança ValorInvalidoException se houver chave desconhecida ou valor fora do permitido. */
	void validar(Map<String, Integer> respostas);
}
