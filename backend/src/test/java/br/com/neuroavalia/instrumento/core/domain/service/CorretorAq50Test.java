package br.com.neuroavalia.instrumento.core.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.instrumento.core.domain.model.FaixaAq;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoAq;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;

/**
 * Chave do AQ-50 (Baron-Cohen et al., 2001). Concordar, total ou parcialmente, vale 1 ponto nos 24 itens de chave
 * direta. Discordar vale 1 ponto nos outros 26. Corte de 26 em amostra clínica (Woodbury-Smith et al., 2005) e
 * faixa elevada a partir de 32.
 *
 * Estado vermelho: CorretorAq50.corrigir lança UnsupportedOperationException.
 */
class CorretorAq50Test {

	private static final Set<Integer> CHAVE_CONCORDANCIA = Set.of(
			2, 4, 5, 6, 7, 9, 12, 13, 16, 18, 19, 20, 21, 22, 23, 26, 33, 35, 39, 41, 42, 43, 45, 46);

	private static final int CONCORDO_TOTALMENTE = 1;
	private static final int CONCORDO_PARCIALMENTE = 2;
	private static final int DISCORDO_PARCIALMENTE = 3;
	private static final int DISCORDO_TOTALMENTE = 4;

	private final CorretorAq50 corretor = new CorretorAq50();

	/** Respostas que pontuam em todos os itens. */
	private static Respostas perfilMaximo() {
		Respostas r = Respostas.novas();
		for (int i = 1; i <= 50; i++) {
			r.item(i, CHAVE_CONCORDANCIA.contains(i) ? CONCORDO_TOTALMENTE : DISCORDO_TOTALMENTE);
		}
		return r;
	}

	/** Perfil máximo com os n primeiros itens invertidos, para chegar a 50 - n pontos. */
	private static Respostas perfilComPontos(int pontos) {
		Respostas r = perfilMaximo();
		for (int i = 1; i <= 50 - pontos; i++) {
			r.item(i, CHAVE_CONCORDANCIA.contains(i) ? DISCORDO_TOTALMENTE : CONCORDO_TOTALMENTE);
		}
		return r;
	}

	@Test
	void concordarComTudoPontuaSoNaChaveDireta() {
		ResultadoAq r = corretor.corrigir(Respostas.todos(50, CONCORDO_TOTALMENTE).mapa());
		assertEquals(24, r.pontos());
		assertEquals(FaixaAq.ABAIXO_DO_CORTE, r.faixa());
	}

	@Test
	void discordarDeTudoPontuaSoNaChaveInversa() {
		ResultadoAq r = corretor.corrigir(Respostas.todos(50, DISCORDO_TOTALMENTE).mapa());
		assertEquals(26, r.pontos());
		assertEquals(FaixaAq.RASTREIO_POSITIVO, r.faixa());
	}

	@Test
	void concordanciaParcialValeIgualATotal() {
		assertEquals(24, corretor.corrigir(Respostas.todos(50, CONCORDO_PARCIALMENTE).mapa()).pontos());
		assertEquals(26, corretor.corrigir(Respostas.todos(50, DISCORDO_PARCIALMENTE).mapa()).pontos());
	}

	@Test
	void limitesDasFaixas() {
		assertEquals(FaixaAq.ABAIXO_DO_CORTE, corretor.corrigir(perfilComPontos(25).mapa()).faixa());
		assertEquals(FaixaAq.RASTREIO_POSITIVO, corretor.corrigir(perfilComPontos(26).mapa()).faixa());
		assertEquals(FaixaAq.RASTREIO_POSITIVO, corretor.corrigir(perfilComPontos(31).mapa()).faixa());
		assertEquals(FaixaAq.ELEVADO, corretor.corrigir(perfilComPontos(32).mapa()).faixa());
	}

	@Test
	void perfilMaximoPreencheAsCincoSubescalas() {
		ResultadoAq r = corretor.corrigir(perfilMaximo().mapa());
		assertEquals(50, r.pontos());
		List<Subescala> sub = r.resumo().subescalas();
		assertEquals(List.of("social", "mudanca", "detalhe", "comunicacao", "imaginacao"),
				sub.stream().map(Subescala::id).toList());
		sub.forEach(s -> assertEquals(10, s.pontos(), s.id()));
	}

	@Test
	void subescalaUsaOsItensCertos() {
		// Atenção a detalhes: 5, 6, 9, 12, 19, 23, 28, 29, 30, 49. Só esses pontuam aqui.
		Respostas r = perfilComPontos(0);
		for (int i : new int[] { 5, 6, 9, 12, 19, 23, 28, 29, 30, 49 }) {
			r.item(i, CHAVE_CONCORDANCIA.contains(i) ? CONCORDO_TOTALMENTE : DISCORDO_TOTALMENTE);
		}
		ResultadoAq res = corretor.corrigir(r.mapa());
		assertEquals(10, res.pontos());
		assertEquals(10, res.resumo().subescalas().get(2).pontos());
	}

	@Test
	void incompletoNaoTemFaixa() {
		ResultadoAq r = corretor.corrigir(Respostas.todos(49, CONCORDO_TOTALMENTE).mapa());
		assertFalse(r.resumo().completo());
		assertNull(r.faixa());
	}
}
