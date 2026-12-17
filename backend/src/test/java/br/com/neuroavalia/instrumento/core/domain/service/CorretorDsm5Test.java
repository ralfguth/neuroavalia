package br.com.neuroavalia.instrumento.core.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.instrumento.core.domain.model.ApresentacaoTdah;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoDsmTdah;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoDsmTea;

/**
 * Regras do DSM-5-TR. TDAH em adultos exige 5 ou mais sintomas em um domínio e os critérios B a E. TEA exige A1 a
 * A3, pelo menos 2 de B1 a B4 e os critérios C a E.
 *
 * Estado vermelho: os dois corretores lançam UnsupportedOperationException.
 */
class CorretorDsm5Test {

	private final CorretorDsm5Tdah tdah = new CorretorDsm5Tdah();
	private final CorretorDsm5Tea tea = new CorretorDsm5Tea();

	/** Checklist de TDAH com d sintomas de desatenção, h de hiperatividade e B a E conforme indicado. */
	private static Respostas checklistTdah(int d, int h, boolean be) {
		Respostas r = Respostas.todos(22, 0);
		for (int i = 1; i <= d; i++) {
			r.item(i, 1);
		}
		for (int i = 10; i < 10 + h; i++) {
			r.item(i, 1);
		}
		for (int i = 19; i <= 22; i++) {
			r.item(i, be ? 1 : 0);
		}
		return r;
	}

	@Test
	void cincoSintomasDeDesatencaoComBaEAtende() {
		ResultadoDsmTdah r = tdah.corrigir(checklistTdah(5, 0, true).mapa());
		assertTrue(r.atendido());
		assertEquals(ApresentacaoTdah.PREDOMINANTEMENTE_DESATENTA, r.apresentacao());
	}

	@Test
	void doisDominiosComCincoSaoApresentacaoCombinada() {
		assertEquals(ApresentacaoTdah.COMBINADA, tdah.corrigir(checklistTdah(5, 5, true).mapa()).apresentacao());
	}

	@Test
	void hiperatividadeIsolada() {
		ResultadoDsmTdah r = tdah.corrigir(checklistTdah(4, 6, true).mapa());
		assertEquals(ApresentacaoTdah.PREDOMINANTEMENTE_HIPERATIVA_IMPULSIVA, r.apresentacao());
		assertEquals(4, r.desatencao());
		assertEquals(6, r.hiperatividade());
	}

	@Test
	void quatroEQuatroNaoBastam() {
		ResultadoDsmTdah r = tdah.corrigir(checklistTdah(4, 4, true).mapa());
		assertFalse(r.sintomasSuficientes());
		assertFalse(r.atendido());
		assertNull(r.apresentacao());
	}

	@Test
	void sintomasSemCriterioBNaoAtendem() {
		Respostas resp = checklistTdah(6, 0, true).item(19, 0);
		ResultadoDsmTdah r = tdah.corrigir(resp.mapa());
		assertTrue(r.sintomasSuficientes());
		assertFalse(r.criteriosBaEAtendidos());
		assertFalse(r.atendido());
	}

	@Test
	void tdahIncompletoNaoAtende() {
		ResultadoDsmTdah r = tdah.corrigir(Respostas.todos(18, 1).mapa());
		assertFalse(r.resumo().completo());
		assertFalse(r.atendido());
	}

	/** Checklist de TEA com a critérios A, b critérios B e C a E conforme indicado. */
	private static Respostas checklistTea(int a, int b, boolean ce) {
		Respostas r = Respostas.todos(10, 0);
		for (int i = 1; i <= a; i++) {
			r.item(i, 1);
		}
		for (int i = 4; i < 4 + b; i++) {
			r.item(i, 1);
		}
		for (int i = 8; i <= 10; i++) {
			r.item(i, ce ? 1 : 0);
		}
		return r;
	}

	@Test
	void teaCompletoAtende() {
		ResultadoDsmTea r = tea.corrigir(checklistTea(3, 2, true).mapa());
		assertTrue(r.nucleoAtendido());
		assertTrue(r.atendido());
	}

	@Test
	void teaExigeTodosOsCriteriosA() {
		ResultadoDsmTea r = tea.corrigir(checklistTea(2, 4, true).mapa());
		assertEquals(2, r.criteriosA());
		assertFalse(r.nucleoAtendido());
		assertFalse(r.atendido());
	}

	@Test
	void teaExigeDoisCriteriosB() {
		assertFalse(tea.corrigir(checklistTea(3, 1, true).mapa()).nucleoAtendido());
	}

	@Test
	void teaComNucleoSemCriterioDNaoAtende() {
		ResultadoDsmTea r = tea.corrigir(checklistTea(3, 2, true).item(9, 0).mapa());
		assertTrue(r.nucleoAtendido());
		assertFalse(r.criteriosCaEAtendidos());
		assertFalse(r.atendido());
	}
}
