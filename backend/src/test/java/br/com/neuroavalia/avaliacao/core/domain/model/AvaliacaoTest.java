package br.com.neuroavalia.avaliacao.core.domain.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.shared.core.domain.exception.ValorInvalidoException;

/**
 * Regras da avaliação: identificador obrigatório, paciente adulto (os instrumentos e pontos de corte do catálogo
 * são para adultos) e respostas substituídas por instrumento.
 *
 * Estado vermelho: Avaliacao.nova e registrarRespostas lançam UnsupportedOperationException.
 */
class AvaliacaoTest {

	private static final Instant AGORA = Instant.parse("2026-12-17T12:00:00Z");

	@Test
	void criaComIdentificadorEDatas() {
		Avaliacao a = Avaliacao.nova(UUID.randomUUID(), new Paciente("P-001", LocalDate.of(1990, 5, 1)), null, AGORA);
		assertEquals("P-001", a.paciente().identificador());
		assertEquals(AGORA, a.criadaEm());
		assertEquals(AGORA, a.atualizadaEm());
		assertEquals(0, a.aplicacoes().size());
	}

	@Test
	void exigeIdentificador() {
		assertThrows(ValorInvalidoException.class,
				() -> Avaliacao.nova(UUID.randomUUID(), new Paciente("  ", null), null, AGORA));
		assertThrows(ValorInvalidoException.class,
				() -> Avaliacao.nova(UUID.randomUUID(), new Paciente(null, null), null, AGORA));
	}

	@Test
	void recusaPacienteMenorDeIdade() {
		// 17 anos completos em 17/12/2026.
		assertThrows(ValorInvalidoException.class, () -> Avaliacao.nova(UUID.randomUUID(),
				new Paciente("P-002", LocalDate.of(2009, 12, 17)), null, AGORA));
	}

	@Test
	void aceitaQuemFaz18NoDia() {
		assertDoesNotThrow(() -> Avaliacao.nova(UUID.randomUUID(),
				new Paciente("P-003", LocalDate.of(2008, 12, 17)), null, AGORA));
	}

	@Test
	void registrarSubstituiRespostasDoInstrumento() {
		Avaliacao a = Avaliacao.nova(UUID.randomUUID(), new Paciente("P-004", null), null, AGORA);
		Instant depois = AGORA.plusSeconds(60);
		a.registrarRespostas("asrs18", Map.of("1", 2, "2", 3), AGORA);
		a.registrarRespostas("asrs18", Map.of("1", 4), depois);
		assertEquals(Map.of("1", 4), a.aplicacao("asrs18").orElseThrow().respostas());
		assertEquals(depois, a.atualizadaEm());
		assertEquals(1, a.aplicacoes().size());
	}
}
