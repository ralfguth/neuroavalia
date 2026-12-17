package br.com.neuroavalia.instrumento.core.domain.model;

import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Frase de interpretação e a referência que a sustenta. */
public record Interpretacao(String texto, Referencia referencia) {
}
