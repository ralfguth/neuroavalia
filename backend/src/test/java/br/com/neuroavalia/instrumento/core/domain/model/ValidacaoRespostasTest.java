package br.com.neuroavalia.instrumento.core.domain.model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.instrumento.core.domain.catalogo.Aq50;
import br.com.neuroavalia.instrumento.core.domain.catalogo.Asrs18;
import br.com.neuroavalia.instrumento.core.domain.catalogo.Wechsler;
import br.com.neuroavalia.shared.core.domain.exception.ValorInvalidoException;

/**
 * Resposta fora do instrumento não pode ser gravada, porque o corretor a leria como válida. Um 0 no AQ-50, que vai
 * de 1 a 4, seria contado como concordância.
 *
 * Estado vermelho, conferido a posteriori: com as checagens de validar removidas, os casos de rejeição passam sem
 * exceção.
 */
class ValidacaoRespostasTest {

	@Test
	void aceitaRespostasDoInstrumento() {
		assertDoesNotThrow(() -> Asrs18.INSTRUMENTO.validar(Map.of("1", 0, "18", 4)));
		assertDoesNotThrow(() -> Wechsler.INSTRUMENTO.validar(Map.of("qit", 130)));
	}

	@Test
	void rejeitaValorForaDasOpcoes() {
		assertThrows(ValorInvalidoException.class, () -> Aq50.INSTRUMENTO.validar(Map.of("1", 0)));
		assertThrows(ValorInvalidoException.class, () -> Asrs18.INSTRUMENTO.validar(Map.of("1", 5)));
	}

	@Test
	void rejeitaItemInexistente() {
		assertThrows(ValorInvalidoException.class, () -> Asrs18.INSTRUMENTO.validar(Map.of("19", 1)));
	}

	@Test
	void rejeitaValorNulo() {
		Map<String, Integer> r = new HashMap<>();
		r.put("1", null);
		assertThrows(ValorInvalidoException.class, () -> Asrs18.INSTRUMENTO.validar(r));
	}

	@Test
	void rejeitaEscoreForaDaFaixaOuCampoDesconhecido() {
		assertThrows(ValorInvalidoException.class, () -> Wechsler.INSTRUMENTO.validar(Map.of("qit", 200)));
		assertThrows(ValorInvalidoException.class, () -> Wechsler.INSTRUMENTO.validar(Map.of("xyz", 100)));
	}
}
