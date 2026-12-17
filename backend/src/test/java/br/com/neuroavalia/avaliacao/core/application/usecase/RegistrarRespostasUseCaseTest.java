package br.com.neuroavalia.avaliacao.core.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.avaliacao.core.application.port.out.ValidadorRespostas;
import br.com.neuroavalia.avaliacao.core.application.usecase.input.CriarAvaliacao;
import br.com.neuroavalia.avaliacao.core.application.usecase.input.RegistrarRespostas;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import br.com.neuroavalia.shared.core.domain.exception.NaoEncontradoException;
import br.com.neuroavalia.shared.core.domain.exception.ValorInvalidoException;

/**
 * O caso de uso valida as respostas no contexto Instrumento antes de gravar. Resposta inválida não chega ao
 * repositório.
 *
 * Estado vermelho: RegistrarRespostasUseCase.execute lança UnsupportedOperationException.
 */
class RegistrarRespostasUseCaseTest {

	private final Clock clock = Clock.fixed(Instant.parse("2026-12-17T12:00:00Z"), ZoneOffset.UTC);
	private final RepositorioEmMemoria repo = new RepositorioEmMemoria();
	private final ValidadorRespostas validador = (id, respostas) -> {
		if (respostas.containsValue(99)) {
			throw new ValorInvalidoException("inválido");
		}
	};
	private final BuscarAvaliacaoUseCase buscar = new BuscarAvaliacaoUseCase(repo);
	private final RegistrarRespostasUseCase registrar = new RegistrarRespostasUseCase(buscar, validador, repo, clock);

	private Avaliacao criar() {
		return new CriarAvaliacaoUseCase(repo, clock).execute(new CriarAvaliacao("P-1", null, null));
	}

	@Test
	void gravaRespostasValidas() {
		UUID id = criar().id();
		registrar.execute(new RegistrarRespostas(id, "asrs18", Map.of("1", 3)));
		assertEquals(Map.of("1", 3), repo.dados.get(id).aplicacao("asrs18").orElseThrow().respostas());
	}

	@Test
	void naoGravaRespostaInvalida() {
		UUID id = criar().id();
		assertThrows(ValorInvalidoException.class,
				() -> registrar.execute(new RegistrarRespostas(id, "asrs18", Map.of("1", 99))));
		assertTrue(repo.dados.get(id).aplicacao("asrs18").isEmpty());
	}

	@Test
	void avaliacaoInexistente() {
		assertThrows(NaoEncontradoException.class,
				() -> registrar.execute(new RegistrarRespostas(UUID.randomUUID(), "asrs18", Map.of())));
	}
}
