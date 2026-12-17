package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.com.neuroavalia.instrumento.core.domain.catalogo.Dsm5;
import br.com.neuroavalia.instrumento.core.domain.model.Interpretacao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoDsmTea;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Critérios de TEA do DSM-5-TR. */
public class CorretorDsm5Tea implements Corretor {

	static final int TOTAL_ITENS = 10;
	static final List<Integer> CRITERIOS_A = Itens.faixa(1, 3);
	static final List<Integer> CRITERIOS_B = Itens.faixa(4, 7);
	static final List<Integer> CRITERIOS_C_A_E = Itens.faixa(8, 10);
	static final int MINIMO_B = 2;

	@Override
	public String instrumentoId() {
		return Dsm5.ID_TEA;
	}

	@Override
	public ResultadoDsmTea corrigir(Map<String, Integer> respostas) {
		int respondidos = Itens.respondidos(respostas, TOTAL_ITENS);
		boolean completo = respondidos == TOTAL_ITENS;

		int a = Itens.marcados(respostas, CRITERIOS_A);
		int b = Itens.marcados(respostas, CRITERIOS_B);
		boolean ce = Itens.marcados(respostas, CRITERIOS_C_A_E) == CRITERIOS_C_A_E.size();
		boolean nucleo = a == CRITERIOS_A.size() && b >= MINIMO_B;
		boolean atendido = completo && nucleo && ce;

		List<Interpretacao> interpretacoes = new ArrayList<>();
		if (completo) {
			if (atendido) {
				interpretacoes.add(new Interpretacao("Critérios A a E marcados como presentes.", Referencia.DSM_5));
			} else if (nucleo) {
				interpretacoes.add(new Interpretacao(
						"Critérios A e B presentes, mas algum dos critérios C a E não foi marcado.", Referencia.DSM_5));
			} else {
				interpretacoes.add(new Interpretacao("Critério A com " + a + " de 3 e critério B com " + b
						+ " de 4 (são exigidos 3 e 2).", Referencia.DSM_5));
			}
		}

		ResultadoCorrecao resumo = new ResultadoCorrecao(Dsm5.ID_TEA, completo, respondidos, TOTAL_ITENS, null,
				List.of(new Subescala("a", "A. Comunicação e interação social", a, 3),
						new Subescala("b", "B. Padrões restritos e repetitivos", b, 4)),
				interpretacoes);
		return new ResultadoDsmTea(resumo, a, b, ce, nucleo, atendido);
	}
}
