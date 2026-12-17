package br.com.neuroavalia.instrumento.core.domain.catalogo;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.model.Item;
import br.com.neuroavalia.instrumento.core.domain.model.OpcaoResposta;
import br.com.neuroavalia.instrumento.core.domain.model.Questionario;
import br.com.neuroavalia.instrumento.core.domain.model.Respondente;
import br.com.neuroavalia.instrumento.core.domain.model.Secao;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** AQ-50 (Autism-Spectrum Quotient), Baron-Cohen et al. (2001). Concordância em 4 pontos. */
public final class Aq50 {

	public static final String ID = "aq50";

	public static final Questionario INSTRUMENTO = new Questionario(
			"aq50",
			"Quociente do Espectro Autista (AQ-50)",
			"AQ-50",
			Respondente.PACIENTE,
			"Marque o quanto concorda com cada item.",
			List.of(
				new OpcaoResposta(1, "Concordo totalmente"),
				new OpcaoResposta(2, "Concordo parcialmente"),
				new OpcaoResposta(3, "Discordo parcialmente"),
				new OpcaoResposta(4, "Discordo totalmente")),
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
				new Item(18, "Item 18"),
				new Item(19, "Item 19"),
				new Item(20, "Item 20"),
				new Item(21, "Item 21"),
				new Item(22, "Item 22"),
				new Item(23, "Item 23"),
				new Item(24, "Item 24"),
				new Item(25, "Item 25"),
				new Item(26, "Item 26"),
				new Item(27, "Item 27"),
				new Item(28, "Item 28"),
				new Item(29, "Item 29"),
				new Item(30, "Item 30"),
				new Item(31, "Item 31"),
				new Item(32, "Item 32"),
				new Item(33, "Item 33"),
				new Item(34, "Item 34"),
				new Item(35, "Item 35"),
				new Item(36, "Item 36"),
				new Item(37, "Item 37"),
				new Item(38, "Item 38"),
				new Item(39, "Item 39"),
				new Item(40, "Item 40"),
				new Item(41, "Item 41"),
				new Item(42, "Item 42"),
				new Item(43, "Item 43"),
				new Item(44, "Item 44"),
				new Item(45, "Item 45"),
				new Item(46, "Item 46"),
				new Item(47, "Item 47"),
				new Item(48, "Item 48"),
				new Item(49, "Item 49"),
				new Item(50, "Item 50")),
			List.of(),
			List.of(Referencia.BARON_COHEN_2001, Referencia.WOODBURY_SMITH_2005),
			"O texto dos itens é protegido (Autism Research Centre, Universidade de Cambridge) e não está incluído neste repositório. A estrutura e a correção seguem Baron-Cohen et al. (2001).");

	private Aq50() {
	}
}
