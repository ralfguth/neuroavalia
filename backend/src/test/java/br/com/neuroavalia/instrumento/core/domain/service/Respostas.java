package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.HashMap;
import java.util.Map;

/** Montador de respostas para os testes. */
final class Respostas {

	private final Map<String, Integer> mapa = new HashMap<>();

	static Respostas novas() {
		return new Respostas();
	}

	/** Mesmo valor para os itens de 1 a n. */
	static Respostas todos(int n, int valor) {
		Respostas r = new Respostas();
		for (int i = 1; i <= n; i++) {
			r.item(i, valor);
		}
		return r;
	}

	Respostas item(int numero, int valor) {
		mapa.put(String.valueOf(numero), valor);
		return this;
	}

	Respostas campo(String id, int valor) {
		mapa.put(id, valor);
		return this;
	}

	Map<String, Integer> mapa() {
		return mapa;
	}
}
