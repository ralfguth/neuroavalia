package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.com.neuroavalia.instrumento.core.domain.catalogo.Aq50;
import br.com.neuroavalia.instrumento.core.domain.model.FaixaAq;
import br.com.neuroavalia.instrumento.core.domain.model.Interpretacao;
import br.com.neuroavalia.instrumento.core.domain.model.Pontuacao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoAq;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Correção do AQ-50 (Baron-Cohen et al., 2001). */
public class CorretorAq50 implements Corretor {

	static final int TOTAL_ITENS = 50;
	/** Itens que pontuam na concordância. Os demais pontuam na discordância. */
	static final List<Integer> CHAVE_CONCORDANCIA = List.of(
			2, 4, 5, 6, 7, 9, 12, 13, 16, 18, 19, 20, 21, 22, 23, 26, 33, 35, 39, 41, 42, 43, 45, 46);
	/** Opções 1 e 2 são concordância. 3 e 4 são discordância. */
	static final int MAIOR_VALOR_DE_CONCORDANCIA = 2;
	static final int CORTE_RASTREIO = 26;
	static final int CORTE_ELEVADO = 32;

	private record DefSubescala(String id, String rotulo, List<Integer> itens) {
	}

	private static final List<DefSubescala> SUBESCALAS = List.of(
			new DefSubescala("social", "Habilidade social", List.of(1, 11, 13, 15, 22, 36, 44, 45, 47, 48)),
			new DefSubescala("mudanca", "Mudança de foco da atenção", List.of(2, 4, 10, 16, 25, 32, 34, 37, 43, 46)),
			new DefSubescala("detalhe", "Atenção a detalhes", List.of(5, 6, 9, 12, 19, 23, 28, 29, 30, 49)),
			new DefSubescala("comunicacao", "Comunicação", List.of(7, 17, 18, 26, 27, 31, 33, 35, 38, 39)),
			new DefSubescala("imaginacao", "Imaginação", List.of(3, 8, 14, 20, 21, 24, 40, 41, 42, 50)));

	@Override
	public String instrumentoId() {
		return Aq50.ID;
	}

	@Override
	public ResultadoAq corrigir(Map<String, Integer> respostas) {
		int respondidos = Itens.respondidos(respostas, TOTAL_ITENS);
		boolean completo = respondidos == TOTAL_ITENS;

		List<Subescala> subescalas = SUBESCALAS.stream()
				.map(s -> new Subescala(s.id(), s.rotulo(), pontos(respostas, s.itens()), s.itens().size()))
				.toList();
		int total = subescalas.stream().mapToInt(Subescala::pontos).sum();

		FaixaAq faixa = null;
		List<Interpretacao> interpretacoes = new ArrayList<>();
		if (completo) {
			faixa = total >= CORTE_ELEVADO ? FaixaAq.ELEVADO
					: total >= CORTE_RASTREIO ? FaixaAq.RASTREIO_POSITIVO
					: FaixaAq.ABAIXO_DO_CORTE;
			switch (faixa) {
				case ELEVADO -> interpretacoes.add(new Interpretacao("Pontuação " + total
						+ ", na faixa de 32 ou mais, em que estavam 80% dos adultos autistas e 2% dos controles do estudo original.",
						Referencia.BARON_COHEN_2001));
				case RASTREIO_POSITIVO -> interpretacoes.add(new Interpretacao("Pontuação " + total
						+ ", acima do corte de 26 sugerido para encaminhamento em amostra clínica.",
						Referencia.WOODBURY_SMITH_2005));
				case ABAIXO_DO_CORTE -> interpretacoes.add(new Interpretacao("Pontuação " + total
						+ ", abaixo do corte de 26. Um AQ baixo não exclui TEA, sobretudo com camuflagem social.",
						Referencia.WOODBURY_SMITH_2005));
			}
		}

		ResultadoCorrecao resumo = new ResultadoCorrecao(Aq50.ID, completo, respondidos, TOTAL_ITENS,
				new Pontuacao(total, TOTAL_ITENS, "AQ total"), subescalas, interpretacoes);
		return new ResultadoAq(resumo, total, faixa);
	}

	private static int pontos(Map<String, Integer> respostas, List<Integer> itens) {
		int n = 0;
		for (int item : itens) {
			Integer valor = Itens.valor(respostas, item);
			if (valor == null) {
				continue;
			}
			boolean concordou = valor <= MAIOR_VALOR_DE_CONCORDANCIA;
			if (concordou == CHAVE_CONCORDANCIA.contains(item)) {
				n++;
			}
		}
		return n;
	}
}
