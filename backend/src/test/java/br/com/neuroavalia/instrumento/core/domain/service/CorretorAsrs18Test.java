package br.com.neuroavalia.instrumento.core.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.instrumento.core.domain.model.ResultadoAsrs;

/**
 * Regra da folha oficial da ASRS v1.1 (Kessler et al., 2005). Itens 1, 2, 3, 9, 12, 16 e 18 entram na faixa
 * sombreada a partir de "algumas vezes" (2). Os demais, a partir de "frequentemente" (3). Parte A positiva com 4 ou
 * mais itens sombreados entre os 6 primeiros.
 *
 * Estado vermelho: CorretorAsrs18.corrigir lança UnsupportedOperationException.
 */
class CorretorAsrs18Test {

	private final CorretorAsrs18 corretor = new CorretorAsrs18();

	@Test
	void parteAComTresSombreadosNaoEPositiva() {
		// 1 a 3 em "algumas vezes" contam; 4 a 6 em "algumas vezes" não contam.
		ResultadoAsrs r = corretor.corrigir(Respostas.todos(18, 2).mapa());
		assertEquals(3, r.sombreadosParteA());
		assertFalse(r.parteAPositiva());
	}

	@Test
	void parteAComQuatroSombreadosEPositiva() {
		ResultadoAsrs r = corretor.corrigir(Respostas.todos(18, 2).item(4, 3).mapa());
		assertEquals(4, r.sombreadosParteA());
		assertTrue(r.parteAPositiva());
	}

	@Test
	void limiarDependeDoItem() {
		// Item 9 conta a partir de 2. Item 7 só a partir de 3.
		ResultadoAsrs r = corretor.corrigir(Respostas.todos(18, 0).item(9, 2).item(7, 2).mapa());
		assertEquals(1, r.sombreadosDesatencao());
		assertEquals(0, r.sombreadosHiperatividade());
	}

	@Test
	void pontuacaoMaximaSeparaDominios() {
		ResultadoAsrs r = corretor.corrigir(Respostas.todos(18, 4).mapa());
		assertEquals(72, r.resumo().pontuacao().pontos());
		assertEquals(72, r.resumo().pontuacao().maximo());
		assertEquals(36, r.resumo().subescalas().get(0).pontos());
		assertEquals(36, r.resumo().subescalas().get(1).pontos());
		assertEquals(9, r.sombreadosDesatencao());
		assertEquals(9, r.sombreadosHiperatividade());
		assertTrue(r.resumo().completo());
	}

	@Test
	void hiperatividadeUsaOsItensCertos() {
		// Itens de hiperatividade e impulsividade: 5, 6, 12 a 18.
		Respostas resp = Respostas.todos(18, 0);
		for (int i : new int[] { 5, 6, 12, 13, 14, 15, 16, 17, 18 }) {
			resp.item(i, 4);
		}
		ResultadoAsrs r = corretor.corrigir(resp.mapa());
		assertEquals(0, r.resumo().subescalas().get(0).pontos());
		assertEquals(36, r.resumo().subescalas().get(1).pontos());
	}

	@Test
	void parteAIncompletaNaoTemResultadoDeTriagem() {
		ResultadoAsrs r = corretor.corrigir(Respostas.novas().item(1, 4).item(2, 4).mapa());
		assertNull(r.parteAPositiva());
		assertFalse(r.resumo().completo());
		assertEquals(2, r.resumo().respondidos());
		assertEquals(18, r.resumo().total());
	}

	@Test
	void parteACompletaJaPermiteTriagemMesmoComParteBPendente() {
		ResultadoAsrs r = corretor.corrigir(Respostas.todos(6, 4).mapa());
		assertTrue(r.parteAPositiva());
		assertFalse(r.resumo().completo());
	}
}
