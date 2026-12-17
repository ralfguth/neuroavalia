package br.com.neuroavalia.instrumento.core.domain.catalogo;

import java.util.List;

import br.com.neuroavalia.instrumento.core.domain.model.CampoEscore;
import br.com.neuroavalia.instrumento.core.domain.model.EntradaEscores;
import br.com.neuroavalia.instrumento.core.domain.model.Respondente;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/**
 * Escores compostos de uma escala Wechsler para adultos aplicada fora da plataforma.
 * Compostos com média 100 e desvio padrão 15. Nenhum item do teste é reproduzido.
 */
public final class Wechsler {

	public static final String ID = "wechsler";

	public static final EntradaEscores INSTRUMENTO = new EntradaEscores(
			ID,
			"Escala Wechsler de Inteligência para Adultos (escores compostos)",
			"WAIS",
			Respondente.CLINICO,
			"Digite os escores compostos obtidos na aplicação padronizada (WAIS-III ou WAIS-IV). "
					+ "O GAI só deve ser informado se calculado pelas tabelas normativas do manual.",
			List.of(
					new CampoEscore("qit", "QI Total (QIT / FSIQ)", 40, 160, true, null),
					new CampoEscore("icv", "Índice de Compreensão Verbal (ICV / VCI)", 40, 160, true, null),
					new CampoEscore("iop", "Índice de Organização ou Raciocínio Perceptual (IOP / PRI)", 40, 160, true, null),
					new CampoEscore("imo", "Índice de Memória Operacional (IMO / WMI)", 40, 160, true, null),
					new CampoEscore("ivp", "Índice de Velocidade de Processamento (IVP / PSI)", 40, 160, true, null),
					new CampoEscore("gai", "Índice de Habilidade Geral (GAI)", 40, 160, false,
							"Opcional. Disponível nas tabelas do WAIS-IV.")),
			List.of(Referencia.WECHSLER_2008, Referencia.RIMM_2008),
			"Somente entrada de escores. Nenhum item do teste é reproduzido.");

	private Wechsler() {
	}
}
