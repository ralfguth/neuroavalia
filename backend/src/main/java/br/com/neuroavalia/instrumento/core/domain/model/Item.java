package br.com.neuroavalia.instrumento.core.domain.model;

/** Item de questionário. O número é o do instrumento original. */
public record Item(int numero, String texto, String ajuda) {

	public Item(int numero, String texto) {
		this(numero, texto, null);
	}
}
