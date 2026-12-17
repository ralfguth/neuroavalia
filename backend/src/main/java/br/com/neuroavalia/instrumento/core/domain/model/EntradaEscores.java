package br.com.neuroavalia.instrumento.core.domain.model;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import br.com.neuroavalia.shared.core.domain.exception.ValorInvalidoException;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Escores obtidos fora da plataforma e digitados pelo clínico. */
public record EntradaEscores(
		String id,
		String nome,
		String sigla,
		Respondente respondente,
		String instrucoes,
		List<CampoEscore> campos,
		List<Referencia> referencias,
		String notaTexto) implements Instrumento {

	@Override
	public void validar(Map<String, Integer> respostas) {
		for (Map.Entry<String, Integer> resposta : respostas.entrySet()) {
			Optional<CampoEscore> campo = campos.stream().filter(c -> c.id().equals(resposta.getKey())).findFirst();
			if (campo.isEmpty()) {
				throw new ValorInvalidoException(sigla + ": campo " + resposta.getKey() + " não existe.");
			}
			Integer valor = resposta.getValue();
			if (valor == null || valor < campo.get().min() || valor > campo.get().max()) {
				throw new ValorInvalidoException(sigla + ": valor " + valor + " fora da faixa em " + resposta.getKey()
						+ " (" + campo.get().min() + " a " + campo.get().max() + ").");
			}
		}
	}
}
