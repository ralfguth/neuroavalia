package br.com.neuroavalia.shared.core.domain.exception;

/** Erro de negócio. O adaptador de entrada decide o status HTTP. */
public class NeuroavaliaException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NeuroavaliaException(String message) {
		super(message);
	}
}
