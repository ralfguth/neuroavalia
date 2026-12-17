package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.util.List;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/**
 * @param compativel verdadeiro quando todas as condições estão em grau COMPATIVEL; senão é hipótese a investigar
 */
public record HipoteseCombinada(List<Condicao> condicoes, boolean compativel, String texto,
		List<Referencia> referencias) {
}
