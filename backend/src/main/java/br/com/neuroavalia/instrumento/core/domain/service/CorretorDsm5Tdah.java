package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.com.neuroavalia.instrumento.core.domain.catalogo.Dsm5;
import br.com.neuroavalia.instrumento.core.domain.model.ApresentacaoTdah;
import br.com.neuroavalia.instrumento.core.domain.model.Interpretacao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoDsmTdah;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Critérios de TDAH do DSM-5-TR para pessoas com 17 anos ou mais. */
public class CorretorDsm5Tdah implements Corretor {

	static final int TOTAL_ITENS = 22;
	static final List<Integer> DESATENCAO = Itens.faixa(1, 9);
	static final List<Integer> HIPERATIVIDADE = Itens.faixa(10, 18);
	static final List<Integer> CRITERIOS_B_A_E = Itens.faixa(19, 22);
	/** Mínimo de sintomas por domínio a partir dos 17 anos. */
	static final int MINIMO_ADULTO = 5;

	@Override
	public String instrumentoId() {
		return Dsm5.ID_TDAH;
	}

	@Override
	public ResultadoDsmTdah corrigir(Map<String, Integer> respostas) {
		int respondidos = Itens.respondidos(respostas, TOTAL_ITENS);
		boolean completo = respondidos == TOTAL_ITENS;

		int d = Itens.marcados(respostas, DESATENCAO);
		int h = Itens.marcados(respostas, HIPERATIVIDADE);
		boolean desatento = d >= MINIMO_ADULTO;
		boolean hiperativo = h >= MINIMO_ADULTO;
		boolean sintomasSuficientes = desatento || hiperativo;
		boolean be = Itens.marcados(respostas, CRITERIOS_B_A_E) == CRITERIOS_B_A_E.size();
		boolean atendido = completo && sintomasSuficientes && be;

		ApresentacaoTdah apresentacao = null;
		if (sintomasSuficientes) {
			apresentacao = desatento && hiperativo ? ApresentacaoTdah.COMBINADA
					: desatento ? ApresentacaoTdah.PREDOMINANTEMENTE_DESATENTA
					: ApresentacaoTdah.PREDOMINANTEMENTE_HIPERATIVA_IMPULSIVA;
		}

		List<Interpretacao> interpretacoes = new ArrayList<>();
		if (completo) {
			if (atendido) {
				interpretacoes.add(new Interpretacao("Critérios A a E marcados como presentes. Apresentação "
						+ rotulo(apresentacao) + ".", Referencia.DSM_5));
			} else if (sintomasSuficientes) {
				interpretacoes.add(new Interpretacao(
						"Número de sintomas suficiente, mas algum dos critérios B a E não foi marcado.",
						Referencia.DSM_5));
			} else {
				interpretacoes.add(new Interpretacao("Menos de 5 sintomas em cada domínio (desatenção " + d
						+ ", hiperatividade e impulsividade " + h + ").", Referencia.DSM_5));
			}
		}

		ResultadoCorrecao resumo = new ResultadoCorrecao(Dsm5.ID_TDAH, completo, respondidos, TOTAL_ITENS, null,
				List.of(new Subescala("desatencao", "Sintomas de desatenção", d, 9),
						new Subescala("hiperatividade", "Sintomas de hiperatividade e impulsividade", h, 9)),
				interpretacoes);
		return new ResultadoDsmTdah(resumo, d, h, sintomasSuficientes, be, atendido, apresentacao);
	}

	static String rotulo(ApresentacaoTdah apresentacao) {
		return switch (apresentacao) {
			case COMBINADA -> "combinada";
			case PREDOMINANTEMENTE_DESATENTA -> "predominantemente desatenta";
			case PREDOMINANTEMENTE_HIPERATIVA_IMPULSIVA -> "predominantemente hiperativa e impulsiva";
		};
	}
}
