package br.com.neuroavalia.shared.core.application.usecase;

public interface UseCase<I, O> {

	O execute(I input);
}
