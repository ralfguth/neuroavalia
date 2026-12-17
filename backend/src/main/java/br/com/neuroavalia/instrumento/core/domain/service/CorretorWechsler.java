package br.com.neuroavalia.instrumento.core.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import br.com.neuroavalia.instrumento.core.domain.catalogo.Wechsler;
import br.com.neuroavalia.instrumento.core.domain.model.CampoEscore;
import br.com.neuroavalia.instrumento.core.domain.model.ClassificacaoAh;
import br.com.neuroavalia.instrumento.core.domain.model.Interpretacao;
import br.com.neuroavalia.instrumento.core.domain.model.Pontuacao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoWechsler;
import br.com.neuroavalia.instrumento.core.domain.model.Subescala;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Interpretação dos escores compostos de uma escala Wechsler para adultos. */
public class CorretorWechsler implements Corretor {

	/** 2 desvios padrão acima da média. */
	static final int CORTE_AH = 130;
	/** 1,5 desvio padrão. */
	static final int DISCREPANCIA_SIGNIFICATIVA = 23;

	@Override
	public String instrumentoId() {
		return Wechsler.ID;
	}

	@Override
	public ResultadoWechsler corrigir(Map<String, Integer> respostas) {
		List<CampoEscore> obrigatorios = Wechsler.INSTRUMENTO.campos().stream().filter(CampoEscore::obrigatorio)
				.toList();
		int respondidos = (int) obrigatorios.stream().filter(c -> respostas.get(c.id()) != null).count();
		boolean completo = respondidos == obrigatorios.size();

		Integer qit = respostas.get("qit");
		Integer icv = respostas.get("icv");
		Integer iop = respostas.get("iop");
		Integer imo = respostas.get("imo");
		Integer ivp = respostas.get("ivp");
		Integer gai = respostas.get("gai");

		ClassificacaoAh classificacao = null;
		Integer discrepancia = null;
		boolean significativa = false;
		List<Interpretacao> interpretacoes = new ArrayList<>();

		if (completo) {
			if (qit >= CORTE_AH || (gai != null && gai >= CORTE_AH)) {
				classificacao = ClassificacaoAh.CRITERIO_PSICOMETRICO_ATENDIDO;
				interpretacoes.add(new Interpretacao("QIT ou GAI de 130 ou mais (2 desvios padrão acima da média).",
						Referencia.WECHSLER_2008));
			} else if (icv >= CORTE_AH || iop >= CORTE_AH) {
				classificacao = ClassificacaoAh.INDICE_DE_RACIOCINIO_ELEVADO;
				interpretacoes.add(new Interpretacao(
						"QIT abaixo de 130, mas com índice de raciocínio (ICV ou IOP) de 130 ou mais.",
						Referencia.RIMM_2008));
			} else {
				classificacao = ClassificacaoAh.NAO_ATENDIDO;
			}

			discrepancia = Math.max(icv, iop) - Math.min(imo, ivp);
			significativa = discrepancia >= DISCREPANCIA_SIGNIFICATIVA;
			if (significativa) {
				interpretacoes.add(new Interpretacao("Diferença de " + discrepancia
						+ " pontos entre o maior índice de raciocínio e o menor índice de eficiência. Com essa dispersão, o QIT pode subestimar a capacidade geral, e o GAI é a medida recomendada.",
						Referencia.RIMM_2008));
			}
		}

		List<Subescala> indices = new ArrayList<>();
		adicionar(indices, "icv", "ICV", icv);
		adicionar(indices, "iop", "IOP", iop);
		adicionar(indices, "imo", "IMO", imo);
		adicionar(indices, "ivp", "IVP", ivp);
		adicionar(indices, "gai", "GAI", gai);

		ResultadoCorrecao resumo = new ResultadoCorrecao(Wechsler.ID, completo, respondidos, obrigatorios.size(),
				qit == null ? null : new Pontuacao(qit, 160, "QIT"), indices, interpretacoes);
		return new ResultadoWechsler(resumo, qit, icv, iop, imo, ivp, gai, classificacao, discrepancia, significativa);
	}

	private static void adicionar(List<Subescala> lista, String id, String rotulo, Integer valor) {
		if (valor != null) {
			lista.add(new Subescala(id, rotulo, valor, 160));
		}
	}
}
