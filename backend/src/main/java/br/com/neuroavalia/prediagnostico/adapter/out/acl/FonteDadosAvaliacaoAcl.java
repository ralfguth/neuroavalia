package br.com.neuroavalia.prediagnostico.adapter.out.acl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.adapter.in.acl.AvaliacaoFacade;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import br.com.neuroavalia.instrumento.adapter.in.acl.InstrumentoFacade;
import br.com.neuroavalia.instrumento.core.domain.catalogo.CatalogoInstrumentos;
import br.com.neuroavalia.instrumento.core.domain.model.ClassificacaoAh;
import br.com.neuroavalia.instrumento.core.domain.model.FaixaAq;
import br.com.neuroavalia.instrumento.core.domain.model.Instrumento;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoAq;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoAsrs;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoCorrecao;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoDsmTdah;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoDsmTea;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoInstrumento;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoWechsler;
import br.com.neuroavalia.prediagnostico.core.application.port.out.FonteDadosAvaliacao;
import br.com.neuroavalia.prediagnostico.core.domain.model.Achados;
import br.com.neuroavalia.prediagnostico.core.domain.model.DadosAvaliacao;
import br.com.neuroavalia.prediagnostico.core.domain.model.ResultadoInstrumentoRelatorio;
import br.com.neuroavalia.prediagnostico.core.domain.model.ResultadoInstrumentoRelatorio.Frase;
import br.com.neuroavalia.prediagnostico.core.domain.model.ResultadoInstrumentoRelatorio.Pontos;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Traduz a avaliação gravada e a correção de cada instrumento para o modelo do pré-diagnóstico. Só entra no motor o
 * instrumento concluído. A ASRS entra com a Parte A completa, que é a triagem validada.
 */
@ApplicationScoped
public class FonteDadosAvaliacaoAcl implements FonteDadosAvaliacao {

	private final AvaliacaoFacade avaliacoes;
	private final InstrumentoFacade instrumentos;

	public FonteDadosAvaliacaoAcl(AvaliacaoFacade avaliacoes, InstrumentoFacade instrumentos) {
		this.avaliacoes = avaliacoes;
		this.instrumentos = instrumentos;
	}

	@Override
	public DadosAvaliacao buscar(UUID avaliacaoId) {
		Avaliacao avaliacao = avaliacoes.buscar(avaliacaoId);
		List<ResultadoInstrumentoRelatorio> resultados = new ArrayList<>();
		Achados achados = Achados.vazio();

		for (Instrumento instrumento : CatalogoInstrumentos.todos()) {
			var aplicacao = avaliacao.aplicacao(instrumento.id());
			if (aplicacao.isEmpty()) {
				continue;
			}
			ResultadoInstrumento r = instrumentos.corrigir(instrumento.id(), aplicacao.get().respostas());
			resultados.add(paraRelatorio(instrumento, r.resumo()));
			achados = acrescentar(achados, r);
		}
		return new DadosAvaliacao(avaliacao.id(), avaliacao.paciente().identificador(),
				avaliacao.paciente().dataNascimento(), resultados, achados);
	}

	static Achados acrescentar(Achados achados, ResultadoInstrumento r) {
		boolean completo = r.resumo().completo();
		return switch (r) {
			case ResultadoAsrs asrs -> asrs.parteAPositiva() == null ? achados
					: achados.comAsrs(new Achados.Asrs(asrs.parteAPositiva(), asrs.sombreadosParteA()));
			case ResultadoAq aq -> !completo ? achados
					: achados.comAq(new Achados.Aq(aq.pontos(), aq.faixa() != FaixaAq.ABAIXO_DO_CORTE,
							aq.faixa() == FaixaAq.ELEVADO));
			case ResultadoDsmTdah d -> !completo ? achados
					: achados.comDsmTdah(new Achados.DsmTdah(d.sintomasSuficientes(), d.atendido(),
							d.apresentacao() == null ? null : d.apresentacao().name().toLowerCase().replace('_', ' ')));
			case ResultadoDsmTea d -> !completo ? achados
					: achados.comDsmTea(new Achados.DsmTea(d.nucleoAtendido(), d.atendido()));
			case ResultadoWechsler w -> !completo ? achados
					: achados.comWechsler(new Achados.Wechsler(
							w.classificacaoAh() == ClassificacaoAh.CRITERIO_PSICOMETRICO_ATENDIDO,
							w.classificacaoAh() != ClassificacaoAh.NAO_ATENDIDO,
							w.discrepancia(), w.discrepanciaSignificativa()));
		};
	}

	private static ResultadoInstrumentoRelatorio paraRelatorio(Instrumento i, ResultadoCorrecao r) {
		Pontos pontuacao = r.pontuacao() == null ? null
				: new Pontos("total", r.pontuacao().rotulo(), r.pontuacao().pontos(), r.pontuacao().maximo());
		return new ResultadoInstrumentoRelatorio(i.id(), i.nome(), i.sigla(), r.completo(), r.respondidos(),
				r.total(), pontuacao,
				r.subescalas().stream().map(s -> new Pontos(s.id(), s.rotulo(), s.pontos(), s.maximo())).toList(),
				r.interpretacoes().stream().map(f -> new Frase(f.texto(), f.referencia())).toList(),
				i.notaTexto());
	}
}
