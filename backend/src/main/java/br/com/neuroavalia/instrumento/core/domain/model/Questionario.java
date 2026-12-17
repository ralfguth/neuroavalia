package br.com.neuroavalia.instrumento.core.domain.model;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import br.com.neuroavalia.shared.core.domain.exception.ValorInvalidoException;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

public record Questionario(
		String id,
		String nome,
		String sigla,
		Respondente respondente,
		String instrucoes,
		List<OpcaoResposta> opcoes,
		List<Item> itens,
		List<Secao> secoes,
		List<Referencia> referencias,
		String notaTexto) implements Instrumento {

	@Override
	public void validar(Map<String, Integer> respostas) {
		Set<String> chaves = itens.stream().map(i -> String.valueOf(i.numero())).collect(Collectors.toSet());
		Set<Integer> valores = opcoes.stream().map(OpcaoResposta::valor).collect(Collectors.toSet());
		for (Map.Entry<String, Integer> resposta : respostas.entrySet()) {
			if (!chaves.contains(resposta.getKey())) {
				throw new ValorInvalidoException(sigla + ": item " + resposta.getKey() + " não existe.");
			}
			if (resposta.getValue() == null || !valores.contains(resposta.getValue())) {
				throw new ValorInvalidoException(
						sigla + ": valor " + resposta.getValue() + " inválido no item " + resposta.getKey() + ".");
			}
		}
	}
}
