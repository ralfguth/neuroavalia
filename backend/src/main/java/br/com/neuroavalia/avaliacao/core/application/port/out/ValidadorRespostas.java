package br.com.neuroavalia.avaliacao.core.application.port.out;

import java.util.Map;

/** Confere se as respostas pertencem ao instrumento. Implementado pelo contexto Instrumento via ACL. */
public interface ValidadorRespostas {

	void validar(String instrumentoId, Map<String, Integer> respostas);
}
