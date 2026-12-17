package br.com.neuroavalia.instrumento.core.domain.catalogo;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.model.Item;
import br.com.neuroavalia.instrumento.core.domain.model.OpcaoResposta;
import br.com.neuroavalia.instrumento.core.domain.model.Questionario;
import br.com.neuroavalia.instrumento.core.domain.model.Respondente;
import br.com.neuroavalia.instrumento.core.domain.model.Secao;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Checklists dos critérios do DSM-5-TR para TDAH e TEA, preenchidos pelo clínico. */
public final class Dsm5 {

	public static final String ID_TDAH = "dsm5-tdah";
	public static final String ID_TEA = "dsm5-tea";

	private static final List<OpcaoResposta> SIM_NAO = List.of(
				new OpcaoResposta(0, "Não"),
				new OpcaoResposta(1, "Sim"));

	private static final String NOTA = "O texto dos critérios do DSM-5-TR é protegido pela APA e não está incluído neste repositório. Cada linha traz só o identificador do critério.";

	public static final Questionario TDAH = new Questionario(
			"dsm5-tdah",
			"Critérios diagnósticos de TDAH (DSM-5-TR)",
			"DSM-5 TDAH",
			Respondente.CLINICO,
			"Marque Sim para cada critério presente, conforme o DSM-5-TR. Use entrevista clínica e, se possível, informante.",
			SIM_NAO,
			List.of(
				new Item(1, "Critério A1, sintoma 1"),
				new Item(2, "Critério A1, sintoma 2"),
				new Item(3, "Critério A1, sintoma 3"),
				new Item(4, "Critério A1, sintoma 4"),
				new Item(5, "Critério A1, sintoma 5"),
				new Item(6, "Critério A1, sintoma 6"),
				new Item(7, "Critério A1, sintoma 7"),
				new Item(8, "Critério A1, sintoma 8"),
				new Item(9, "Critério A1, sintoma 9"),
				new Item(10, "Critério A2, sintoma 1"),
				new Item(11, "Critério A2, sintoma 2"),
				new Item(12, "Critério A2, sintoma 3"),
				new Item(13, "Critério A2, sintoma 4"),
				new Item(14, "Critério A2, sintoma 5"),
				new Item(15, "Critério A2, sintoma 6"),
				new Item(16, "Critério A2, sintoma 7"),
				new Item(17, "Critério A2, sintoma 8"),
				new Item(18, "Critério A2, sintoma 9"),
				new Item(19, "Critério B"),
				new Item(20, "Critério C"),
				new Item(21, "Critério D"),
				new Item(22, "Critério E")),
			List.of(
				new Secao("A1. Desatenção", List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)),
				new Secao("A2. Hiperatividade e impulsividade", List.of(10, 11, 12, 13, 14, 15, 16, 17, 18)),
				new Secao("Critérios B a E", List.of(19, 20, 21, 22))),
			List.of(Referencia.DSM_5),
			NOTA);

	public static final Questionario TEA = new Questionario(
			"dsm5-tea",
			"Critérios diagnósticos de TEA (DSM-5-TR)",
			"DSM-5 TEA",
			Respondente.CLINICO,
			"Marque Sim para cada critério presente, conforme o DSM-5-TR. Use entrevista clínica e, se possível, informante.",
			SIM_NAO,
			List.of(
				new Item(1, "Critério A1"),
				new Item(2, "Critério A2"),
				new Item(3, "Critério A3"),
				new Item(4, "Critério B1"),
				new Item(5, "Critério B2"),
				new Item(6, "Critério B3"),
				new Item(7, "Critério B4"),
				new Item(8, "Critério C"),
				new Item(9, "Critério D"),
				new Item(10, "Critério E")),
			List.of(
				new Secao("A. Comunicação e interação social (todos exigidos)", List.of(1, 2, 3)),
				new Secao("B. Padrões restritos e repetitivos (pelo menos 2)", List.of(4, 5, 6, 7)),
				new Secao("Critérios C a E", List.of(8, 9, 10))),
			List.of(Referencia.DSM_5),
			NOTA);

	private Dsm5() {
	}
}
