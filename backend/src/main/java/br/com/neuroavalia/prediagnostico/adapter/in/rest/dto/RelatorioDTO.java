package br.com.neuroavalia.prediagnostico.adapter.in.rest.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import br.com.neuroavalia.prediagnostico.core.domain.model.Condicao;
import br.com.neuroavalia.prediagnostico.core.domain.model.Hipotese;
import br.com.neuroavalia.prediagnostico.core.domain.model.Relatorio;
import br.com.neuroavalia.prediagnostico.core.domain.model.ResultadoInstrumentoRelatorio;
import br.com.neuroavalia.prediagnostico.core.domain.model.ResultadoInstrumentoRelatorio.Pontos;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/** Relatório na forma REST. Referências vão com a citação completa e uma lista única no fim. */
public record RelatorioDTO(
		UUID avaliacaoId,
		String identificadorPaciente,
		LocalDate dataNascimento,
		Instant geradoEm,
		String aviso,
		List<ResultadoDTO> resultados,
		PreDiagnosticoDTO prediagnostico,
		List<RefDTO> referencias) {

	public record RefDTO(String codigo, String citacao) {
		static RefDTO de(Referencia r) {
			return r == null ? null : new RefDTO(r.name(), r.citacao());
		}
	}

	public record FraseDTO(String texto, RefDTO referencia) {
	}

	public record ResultadoDTO(String instrumentoId, String nome, String sigla, boolean completo, int respondidos,
			int total, Pontos pontuacao, List<Pontos> subescalas, List<FraseDTO> interpretacoes, String notaTexto) {
	}

	public record EvidenciaDTO(String instrumento, String texto, RefDTO referencia) {
	}

	public record HipoteseDTO(String rotulo, String grau, List<EvidenciaDTO> evidencias) {
	}

	public record CombinacaoDTO(List<String> condicoes, boolean compativel, String texto, List<RefDTO> referencias) {
	}

	public record AlertaDTO(String tipo, String texto, List<RefDTO> referencias) {
	}

	public record PreDiagnosticoDTO(Map<String, HipoteseDTO> hipoteses, List<CombinacaoDTO> combinacoes,
			List<AlertaDTO> alertas) {
	}

	public static RelatorioDTO de(Relatorio r) {
		EnumSet<Referencia> usadas = EnumSet.noneOf(Referencia.class);

		List<ResultadoDTO> resultados = r.dados().resultados().stream().map(x -> resultado(x, usadas)).toList();

		Map<String, HipoteseDTO> hipoteses = new LinkedHashMap<>();
		for (Condicao c : Condicao.values()) {
			Hipotese h = r.prediagnostico().hipoteses().get(c);
			hipoteses.put(c.name(), new HipoteseDTO(c.rotulo(), h.grau().name(), h.evidencias().stream()
					.map(e -> new EvidenciaDTO(e.instrumento(), e.texto(), ref(e.referencia(), usadas))).toList()));
		}
		List<CombinacaoDTO> combinacoes = r.prediagnostico().combinacoes().stream()
				.map(c -> new CombinacaoDTO(c.condicoes().stream().map(Enum::name).toList(), c.compativel(),
						c.texto(), c.referencias().stream().map(x -> ref(x, usadas)).toList()))
				.toList();
		List<AlertaDTO> alertas = r.prediagnostico().alertas().stream()
				.map(a -> new AlertaDTO(a.tipo().name(), a.texto(),
						a.referencias().stream().map(x -> ref(x, usadas)).toList()))
				.toList();

		return new RelatorioDTO(r.dados().avaliacaoId(), r.dados().identificadorPaciente(),
				r.dados().dataNascimento(), r.geradoEm(), r.aviso(), resultados,
				new PreDiagnosticoDTO(hipoteses, combinacoes, alertas),
				usadas.stream().map(RefDTO::de).toList());
	}

	private static ResultadoDTO resultado(ResultadoInstrumentoRelatorio x, EnumSet<Referencia> usadas) {
		return new ResultadoDTO(x.instrumentoId(), x.nome(), x.sigla(), x.completo(), x.respondidos(), x.total(),
				x.pontuacao(), x.subescalas(),
				x.interpretacoes().stream().map(f -> new FraseDTO(f.texto(), ref(f.referencia(), usadas))).toList(),
				x.notaTexto());
	}

	private static RefDTO ref(Referencia r, EnumSet<Referencia> usadas) {
		if (r != null) {
			usadas.add(r);
		}
		return RefDTO.de(r);
	}
}
