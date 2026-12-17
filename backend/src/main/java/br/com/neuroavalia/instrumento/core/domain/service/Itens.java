package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.List;
import java.util.Map;

/** Leitura de respostas por número de item. */
final class Itens {

	private Itens() {
	}

	static Integer valor(Map<String, Integer> respostas, int item) {
		return respostas.get(String.valueOf(item));
	}

	static boolean todosRespondidos(Map<String, Integer> respostas, List<Integer> itens) {
		return itens.stream().allMatch(i -> valor(respostas, i) != null);
	}

	static int respondidos(Map<String, Integer> respostas, int totalItens) {
		int n = 0;
		for (int i = 1; i <= totalItens; i++) {
			if (valor(respostas, i) != null) {
				n++;
			}
		}
		return n;
	}

	static int soma(Map<String, Integer> respostas, List<Integer> itens) {
		return itens.stream().map(i -> valor(respostas, i)).filter(v -> v != null).mapToInt(Integer::intValue).sum();
	}

	/** Quantos itens da lista têm valor 1 (checklists Sim/Não). */
	static int marcados(Map<String, Integer> respostas, List<Integer> itens) {
		return (int) itens.stream().filter(i -> Integer.valueOf(1).equals(valor(respostas, i))).count();
	}

	static List<Integer> faixa(int de, int ate) {
		return java.util.stream.IntStream.rangeClosed(de, ate).boxed().toList();
	}
}
