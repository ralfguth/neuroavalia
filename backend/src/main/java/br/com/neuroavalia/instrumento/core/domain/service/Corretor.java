package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.Map;

import br.com.neuroavalia.instrumento.core.domain.model.ResultadoInstrumento;

/** Corrige um instrumento isoladamente, pelos critérios publicados para ele. */
public interface Corretor {

	String instrumentoId();

	ResultadoInstrumento corrigir(Map<String, Integer> respostas);
}
