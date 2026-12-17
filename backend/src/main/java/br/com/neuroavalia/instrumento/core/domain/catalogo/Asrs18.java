package br.com.neuroavalia.instrumento.core.domain.catalogo;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.model.Item;
import br.com.neuroavalia.instrumento.core.domain.model.OpcaoResposta;
import br.com.neuroavalia.instrumento.core.domain.model.Questionario;
import br.com.neuroavalia.instrumento.core.domain.model.Respondente;
import br.com.neuroavalia.instrumento.core.domain.model.Secao;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** ASRS-18 v1.1 (Adult ADHD Self-Report Scale), OMS. Frequência de 0 (nunca) a 4 (muito frequentemente). */
public final class Asrs18 {

	public static final String ID = "asrs18";

	public static final Questionario INSTRUMENTO = new Questionario(
			"asrs18",
			"Escala de Autorrelato de TDAH em Adultos (ASRS-18 v1.1)",
			"ASRS-18",
			Respondente.PACIENTE,
			"Marque a frequência de cada item.",
			List.of(
				new OpcaoResposta(0, "Nunca"),
				new OpcaoResposta(1, "Raramente"),
				new OpcaoResposta(2, "Algumas vezes"),
				new OpcaoResposta(3, "Frequentemente"),
				new OpcaoResposta(4, "Muito frequentemente")),
			List.of(
				new Item(1, "Item 1"),
				new Item(2, "Item 2"),
				new Item(3, "Item 3"),
				new Item(4, "Item 4"),
				new Item(5, "Item 5"),
				new Item(6, "Item 6"),
				new Item(7, "Item 7"),
				new Item(8, "Item 8"),
				new Item(9, "Item 9"),
				new Item(10, "Item 10"),
				new Item(11, "Item 11"),
				new Item(12, "Item 12"),
				new Item(13, "Item 13"),
				new Item(14, "Item 14"),
				new Item(15, "Item 15"),
				new Item(16, "Item 16"),
				new Item(17, "Item 17"),
				new Item(18, "Item 18")),
			List.of(
				new Secao("Parte A", List.of(1, 2, 3, 4, 5, 6)),
				new Secao("Parte B", List.of(7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18))),
			List.of(Referencia.KESSLER_2005, Referencia.MATTOS_2006),
			"O texto dos itens é protegido (OMS, permissões pela NYU) e não está incluído neste repositório. A estrutura e a correção seguem Kessler et al. (2005).");

	private Asrs18() {
	}
}
