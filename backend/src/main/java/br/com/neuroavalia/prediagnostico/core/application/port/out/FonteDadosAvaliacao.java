package br.com.neuroavalia.prediagnostico.core.application.port.out;

import java.util.UUID;

import br.com.neuroavalia.prediagnostico.core.domain.model.DadosAvaliacao;

/** Fornece a avaliação já corrigida. Implementada via ACL sobre os contextos Avaliação e Instrumento. */
public interface FonteDadosAvaliacao {

	DadosAvaliacao buscar(UUID avaliacaoId);
}
