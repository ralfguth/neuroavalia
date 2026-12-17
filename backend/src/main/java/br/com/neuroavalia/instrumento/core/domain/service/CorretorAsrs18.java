package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.com.neuroavalia.instrumento.core.domain.catalogo.Asrs18;
import br.com.neuroavalia.instrumento.core.domain.model.Interpretacao;
import br.com.neuroavalia.instrumento.core.domain.model.Pontuacao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoAsrs;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Correção da ASRS-18 v1.1 pela folha oficial (Kessler et al., 2005). */
public class CorretorAsrs18 implements Corretor {

	static final int TOTAL_ITENS = 18;
	static final List<Integer> PARTE_A = List.of(1, 2, 3, 4, 5, 6);
	static final List<Integer> DESATENCAO = List.of(1, 2, 3, 4, 7, 8, 9, 10, 11);
	static final List<Integer> HIPERATIVIDADE = List.of(5, 6, 12, 13, 14, 15, 16, 17, 18);
	/** Itens que entram na faixa sombreada a partir de "algumas vezes". Os demais, a partir de "frequentemente". */
	static final List<Integer> SOMBREADO_EM_ALGUMAS_VEZES = List.of(1, 2, 3, 9, 12, 16, 18);
	static final int CORTE_PARTE_A = 4;

	@Override
	public String instrumentoId() {
		return Asrs18.ID;
	}

	@Override
	public ResultadoAsrs corrigir(Map<String, Integer> respostas) {
		int respondidos = Itens.respondidos(respostas, TOTAL_ITENS);
		boolean completo = respondidos == TOTAL_ITENS;

		int sombreadosParteA = sombreados(respostas, PARTE_A);
		Boolean parteAPositiva = Itens.todosRespondidos(respostas, PARTE_A)
				? sombreadosParteA >= CORTE_PARTE_A
				: null;
		int sombreadosDesatencao = sombreados(respostas, DESATENCAO);
		int sombreadosHiperatividade = sombreados(respostas, HIPERATIVIDADE);

		int pontosDesatencao = Itens.soma(respostas, DESATENCAO);
		int pontosHiperatividade = Itens.soma(respostas, HIPERATIVIDADE);

		List<Interpretacao> interpretacoes = new ArrayList<>();
		if (Boolean.TRUE.equals(parteAPositiva)) {
			interpretacoes.add(new Interpretacao("Parte A positiva, com " + sombreadosParteA
					+ " de 6 itens na faixa sombreada. Rastreio positivo, que indica investigação clínica.",
					Referencia.KESSLER_2005));
		} else if (Boolean.FALSE.equals(parteAPositiva)) {
			interpretacoes.add(new Interpretacao("Parte A negativa, com " + sombreadosParteA
					+ " de 6 itens na faixa sombreada (o corte é 4).", Referencia.KESSLER_2005));
		}
		if (completo) {
			interpretacoes.add(new Interpretacao("Itens sombreados por domínio, Parte A e B somadas: desatenção "
					+ sombreadosDesatencao + " de 9, hiperatividade e impulsividade " + sombreadosHiperatividade
					+ " de 9.", Referencia.KESSLER_2005));
		}

		ResultadoCorrecao resumo = new ResultadoCorrecao(
				Asrs18.ID,
				completo,
				respondidos,
				TOTAL_ITENS,
				new Pontuacao(pontosDesatencao + pontosHiperatividade, 72, "Soma bruta"),
				List.of(
						new Subescala("desatencao", "Desatenção", pontosDesatencao, 36),
						new Subescala("hiperatividade", "Hiperatividade e impulsividade", pontosHiperatividade, 36)),
				interpretacoes);

		return new ResultadoAsrs(resumo, parteAPositiva, sombreadosParteA, sombreadosDesatencao,
				sombreadosHiperatividade);
	}

	private static int sombreados(Map<String, Integer> respostas, List<Integer> itens) {
		int n = 0;
		for (int item : itens) {
			Integer valor = Itens.valor(respostas, item);
			int limiar = SOMBREADO_EM_ALGUMAS_VEZES.contains(item) ? 2 : 3;
			if (valor != null && valor >= limiar) {
				n++;
			}
		}
		return n;
	}
}
