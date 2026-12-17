package br.com.neuroavalia.prediagnostico.core.domain.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import br.com.neuroavalia.prediagnostico.core.domain.model.Achados;
import br.com.neuroavalia.prediagnostico.core.domain.model.Alerta;
import br.com.neuroavalia.prediagnostico.core.domain.model.Condicao;
import br.com.neuroavalia.prediagnostico.core.domain.model.Evidencia;
import br.com.neuroavalia.prediagnostico.core.domain.model.Grau;
import br.com.neuroavalia.prediagnostico.core.domain.model.Hipotese;
import br.com.neuroavalia.prediagnostico.core.domain.model.HipoteseCombinada;
import br.com.neuroavalia.prediagnostico.core.domain.model.PreDiagnostico;
import br.com.neuroavalia.prediagnostico.core.domain.model.TipoAlerta;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/**
 * Cruza os achados dos instrumentos e levanta hipóteses por condição, combinações e alertas.
 *
 * O registro de critérios feito pelo clínico prevalece sobre o rastreio. Um rastreio positivo não confirmado continua
 * como indício, porque a literatura de dupla excepcionalidade descreve compensação que reduz o prejuízo observável.
 */
public class MotorPreDiagnostico {

	public PreDiagnostico avaliar(Achados achados) {
		Map<Condicao, Hipotese> hipoteses = new EnumMap<>(Condicao.class);
		hipoteses.put(Condicao.TDAH, tdah(achados));
		hipoteses.put(Condicao.TEA, tea(achados));
		hipoteses.put(Condicao.AH, ah(achados));
		return new PreDiagnostico(hipoteses, combinacoes(hipoteses), alertas(achados, hipoteses));
	}

	private Hipotese tdah(Achados a) {
		List<Evidencia> ev = new ArrayList<>();
		if (a.asrs() != null) {
			ev.add(new Evidencia("ASRS-18", a.asrs().parteAPositiva()
					? "Parte A positiva (" + a.asrs().sombreadosParteA() + " de 6 itens sombreados)."
					: "Parte A negativa (" + a.asrs().sombreadosParteA() + " de 6 itens sombreados).",
					Referencia.KESSLER_2005));
		}
		if (a.dsmTdah() != null) {
			String texto = a.dsmTdah().atendido()
					? "Critérios A a E registrados como presentes, apresentação " + a.dsmTdah().apresentacao() + "."
					: a.dsmTdah().sintomasSuficientes()
							? "Sintomas suficientes, mas algum dos critérios B a E não foi confirmado."
							: "Menos de 5 sintomas em cada domínio.";
			ev.add(new Evidencia("DSM-5 TDAH", texto, Referencia.DSM_5));
		}

		Grau grau;
		boolean asrsPositiva = a.asrs() != null && a.asrs().parteAPositiva();
		if (a.dsmTdah() != null) {
			grau = a.dsmTdah().atendido() ? Grau.COMPATIVEL
					: a.dsmTdah().sintomasSuficientes() || asrsPositiva ? Grau.INDICIOS
					: Grau.SEM_INDICIOS;
		} else if (a.asrs() != null) {
			grau = asrsPositiva ? Grau.INDICIOS : Grau.SEM_INDICIOS;
		} else {
			grau = Grau.SEM_DADOS;
		}
		return new Hipotese(Condicao.TDAH, grau, ev);
	}

	private Hipotese tea(Achados a) {
		List<Evidencia> ev = new ArrayList<>();
		if (a.aq() != null) {
			String texto = a.aq().elevado() ? "AQ " + a.aq().pontos() + ", na faixa de 32 ou mais."
					: a.aq().rastreioPositivo() ? "AQ " + a.aq().pontos() + ", acima do corte clínico de 26."
					: "AQ " + a.aq().pontos() + ", abaixo do corte de 26.";
			ev.add(new Evidencia("AQ-50", texto,
					a.aq().elevado() ? Referencia.BARON_COHEN_2001 : Referencia.WOODBURY_SMITH_2005));
		}
		if (a.dsmTea() != null) {
			String texto = a.dsmTea().atendido() ? "Critérios A a E registrados como presentes."
					: a.dsmTea().nucleoAtendido() ? "Critérios A e B presentes, mas algum dos critérios C a E não foi confirmado."
					: "Critérios A e B não atendidos.";
			ev.add(new Evidencia("DSM-5 TEA", texto, Referencia.DSM_5));
		}

		Grau grau;
		boolean aqPositivo = a.aq() != null && a.aq().rastreioPositivo();
		if (a.dsmTea() != null) {
			grau = a.dsmTea().atendido() ? Grau.COMPATIVEL
					: a.dsmTea().nucleoAtendido() || aqPositivo ? Grau.INDICIOS
					: Grau.SEM_INDICIOS;
		} else if (a.aq() != null) {
			grau = aqPositivo ? Grau.INDICIOS : Grau.SEM_INDICIOS;
		} else {
			grau = Grau.SEM_DADOS;
		}
		return new Hipotese(Condicao.TEA, grau, ev);
	}

	private Hipotese ah(Achados a) {
		if (a.wechsler() == null) {
			return new Hipotese(Condicao.AH, Grau.SEM_DADOS, List.of());
		}
		Achados.Wechsler w = a.wechsler();
		if (w.criterioPsicometrico()) {
			return new Hipotese(Condicao.AH, Grau.COMPATIVEL, List.of(new Evidencia("WAIS",
					"QIT ou GAI de 130 ou mais (2 desvios padrão acima da média).", Referencia.WECHSLER_2008)));
		}
		if (w.indiceDeRaciocinioElevado()) {
			return new Hipotese(Condicao.AH, Grau.INDICIOS, List.of(new Evidencia("WAIS",
					"QIT abaixo de 130, com índice de raciocínio de 130 ou mais.", Referencia.RIMM_2008)));
		}
		return new Hipotese(Condicao.AH, Grau.SEM_INDICIOS, List.of(new Evidencia("WAIS",
				"Escores compostos abaixo de 130.", Referencia.WECHSLER_2008)));
	}

	private List<HipoteseCombinada> combinacoes(Map<Condicao, Hipotese> h) {
		boolean ah = h.get(Condicao.AH).grau().peloMenos(Grau.INDICIOS);
		boolean tdah = h.get(Condicao.TDAH).grau().peloMenos(Grau.INDICIOS);
		boolean tea = h.get(Condicao.TEA).grau().peloMenos(Grau.INDICIOS);
		List<HipoteseCombinada> lista = new ArrayList<>();

		if (ah && tdah && tea) {
			lista.add(combinacao(h, List.of(Condicao.AH, Condicao.TDAH, Condicao.TEA),
					"Possível dupla excepcionalidade com TDAH e TEA associados. As três condições podem se mascarar "
							+ "mutuamente, e cada critério precisa ser sustentado de forma independente.",
					List.of(Referencia.REIS_2014, Referencia.WEBB_2016, Referencia.LAI_2019)));
			return lista;
		}
		if (ah && tdah) {
			lista.add(combinacao(h, List.of(Condicao.AH, Condicao.TDAH),
					"Dupla excepcionalidade (AH e TDAH). A alta capacidade pode compensar e mascarar sintomas, e o "
							+ "TDAH pode rebaixar o desempenho e ocultar a AH.",
					List.of(Referencia.REIS_2014, Referencia.WEBB_2016)));
		}
		if (ah && tea) {
			lista.add(combinacao(h, List.of(Condicao.AH, Condicao.TEA),
					"Dupla excepcionalidade (AH e TEA). Diferencie a dificuldade social restrita a pares da mesma "
							+ "idade, comum na AH, do prejuízo social presente em vários contextos, próprio do TEA.",
					List.of(Referencia.REIS_2014, Referencia.WEBB_2016)));
		}
		if (tdah && tea) {
			lista.add(combinacao(h, List.of(Condicao.TDAH, Condicao.TEA),
					"Co-ocorrência de TDAH e TEA. O DSM-5 permite os dois diagnósticos juntos, e o TDAH está entre as "
							+ "co-ocorrências mais frequentes no autismo.",
					List.of(Referencia.DSM_5, Referencia.LAI_2019)));
		}
		return lista;
	}

	private static HipoteseCombinada combinacao(Map<Condicao, Hipotese> h, List<Condicao> condicoes, String texto,
			List<Referencia> refs) {
		boolean compativel = condicoes.stream().allMatch(c -> h.get(c).grau() == Grau.COMPATIVEL);
		return new HipoteseCombinada(condicoes, compativel, texto, refs);
	}

	private List<Alerta> alertas(Achados a, Map<Condicao, Hipotese> h) {
		List<Alerta> lista = new ArrayList<>();
		boolean ah = h.get(Condicao.AH).grau().peloMenos(Grau.INDICIOS);
		Grau tdah = h.get(Condicao.TDAH).grau();

		if (a.wechsler() != null && a.wechsler().discrepanciaSignificativa()) {
			lista.add(new Alerta(TipoAlerta.DISCREPANCIA_COGNITIVA, "Diferença de " + a.wechsler().discrepancia()
					+ " pontos entre os índices de raciocínio e os de eficiência (memória operacional e velocidade). "
					+ "O QIT pode subestimar a capacidade geral. Rebaixamento de IMO e IVP é descrito em adultos com TDAH.",
					List.of(Referencia.RIMM_2008, Referencia.THEILING_2016)));
			if (ah && !tdah.peloMenos(Grau.INDICIOS)) {
				lista.add(new Alerta(TipoAlerta.POSSIVEL_MASCARAMENTO_TDAH,
						"Indícios de AH com perfil cognitivo discrepante e sem indícios de TDAH nos instrumentos "
								+ "aplicados. A alta capacidade pode compensar sintomas. Considere investigar TDAH com "
								+ "informante e história do desenvolvimento.",
						List.of(Referencia.WEBB_2016, Referencia.REIS_2014)));
			}
		}

		if (ah && a.asrs() != null && a.asrs().parteAPositiva() && a.dsmTdah() != null && !a.dsmTdah().atendido()) {
			lista.add(new Alerta(TipoAlerta.RASTREIO_TDAH_NAO_CONFIRMADO_COM_AH,
					"ASRS positiva sem critérios de TDAH confirmados, em pessoa com indícios de AH. A compensação "
							+ "pode reduzir o prejuízo observável (critério D) sem que os sintomas deixem de existir.",
					List.of(Referencia.WEBB_2016)));
		}

		if (ah && a.aq() != null && a.aq().rastreioPositivo()) {
			if (a.dsmTea() != null && !a.dsmTea().atendido()) {
				lista.add(new Alerta(TipoAlerta.RASTREIO_TEA_NAO_CONFIRMADO_COM_AH,
						"AQ acima do corte sem critérios de TEA confirmados, em pessoa com indícios de AH. Adultos "
								+ "autistas descrevem camuflagem social, que pode esconder os critérios na entrevista.",
						List.of(Referencia.HULL_2017, Referencia.WEBB_2016)));
			}
			lista.add(new Alerta(TipoAlerta.AQ_ELEVADO_COM_AH,
					"AQ acima do corte em pessoa com indícios de AH. No estudo original, estudantes de ciências exatas "
							+ "e matemáticos pontuaram acima da média sem serem autistas. Analise as subescalas de "
							+ "habilidade social e comunicação antes de atribuir o resultado a TEA.",
					List.of(Referencia.BARON_COHEN_2001)));
		}
		return lista;
	}
}
