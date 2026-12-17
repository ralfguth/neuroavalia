package br.com.neuroavalia.prediagnostico.core.domain.model;

import java.util.List;
import java.util.Map;

public record PreDiagnostico(Map<Condicao, Hipotese> hipoteses, List<HipoteseCombinada> combinacoes,
		List<Alerta> alertas) {

	public static final String AVISO = "Resultado de apoio à decisão clínica, gerado a partir de instrumentos de rastreio e do "
			+ "registro de critérios feito pelo profissional. Não é diagnóstico. O diagnóstico depende de avaliação "
			+ "clínica completa, história do desenvolvimento e, quando possível, informantes.";
}
