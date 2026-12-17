package br.com.neuroavalia.instrumento.core.domain.catalogo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;
import br.com.neuroavalia.instrumento.core.domain.model.Questionario;

/**
 * Conteúdo que vai para a tela e para o relatório.
 *
 * Estado vermelho: os checklists do DSM-5 saíam com a nota "NOTA_DSM", o nome da constante do rascunho, em vez do
 * texto da nota.
 *
 * Itens licenciados: o repositório é público e não pode conter o texto dos itens da ASRS e do AQ nem dos critérios do
 * DSM (ADR 003). Estado vermelho: o catálogo trazia a tradução de trabalho e a paráfrase.
 */
class CatalogoInstrumentosTest {

	@Test
	void notaDoTextoEFraseENaoNomeDeConstante() {
		for (Instrumento i : CatalogoInstrumentos.todos()) {
			assertFalse(i.notaTexto().matches("[A-Z_]+"), i.id() + ": " + i.notaTexto());
			assertTrue(i.notaTexto().length() > 20, i.id());
		}
	}

	@Test
	void questionariosNumeramItensEmSequenciaComoNoOriginal() {
		for (Instrumento i : CatalogoInstrumentos.todos()) {
			if (i instanceof Questionario q) {
				assertEquals(IntStream.rangeClosed(1, q.itens().size()).boxed().toList(),
						q.itens().stream().map(it -> it.numero()).toList(), q.id());
			}
		}
	}

	@Test
	void escalasLicenciadasTrazemSoMarcacaoNosItens() {
		for (Questionario q : java.util.List.of(Asrs18.INSTRUMENTO, Aq50.INSTRUMENTO)) {
			q.itens().forEach(it -> {
				assertEquals("Item " + it.numero(), it.texto(), q.id());
				assertEquals(null, it.ajuda(), q.id());
			});
		}
	}

	@Test
	void criteriosDoDsmTrazemSoOIdentificador() {
		for (Questionario q : java.util.List.of(Dsm5.TDAH, Dsm5.TEA)) {
			q.itens().forEach(it -> {
				assertTrue(it.texto().matches("Critério [A-E]\\d?(, sintoma \\d)?"), q.id() + ": " + it.texto());
				assertEquals(null, it.ajuda(), q.id());
			});
		}
	}

	@Test
	void quantidadeDeItensDosInstrumentosOriginais() {
		assertEquals(18, Asrs18.INSTRUMENTO.itens().size());
		assertEquals(50, Aq50.INSTRUMENTO.itens().size());
		assertEquals(22, Dsm5.TDAH.itens().size());
		assertEquals(10, Dsm5.TEA.itens().size());
	}
}
