package br.com.neuroavalia.prediagnostico.core.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.prediagnostico.core.domain.model.Achados;
import br.com.neuroavalia.prediagnostico.core.domain.model.Condicao;
import br.com.neuroavalia.prediagnostico.core.domain.model.Grau;
import br.com.neuroavalia.prediagnostico.core.domain.model.HipoteseCombinada;
import br.com.neuroavalia.prediagnostico.core.domain.model.PreDiagnostico;
import br.com.neuroavalia.prediagnostico.core.domain.model.TipoAlerta;
import br.com.neuroavalia.shared.core.domain.valueobject.Referencia;

/**
 * Regras do motor. Por condição: critérios clínicos atendidos dão COMPATIVEL, rastreio positivo ou critérios
 * parciais dão INDICIOS, e o registro clínico prevalece sobre o rastreio. Combinações aparecem quando duas ou mais
 * condições têm pelo menos INDICIOS. Alertas apontam padrões descritos na literatura de dupla excepcionalidade. Toda
 * saída cita uma referência.
 *
 * Estado vermelho: MotorPreDiagnostico.avaliar lança UnsupportedOperationException.
 */
class MotorPreDiagnosticoTest {

	private final MotorPreDiagnostico motor = new MotorPreDiagnostico();

	private static final Achados.Asrs ASRS_POSITIVA = new Achados.Asrs(true, 5);
	private static final Achados.Asrs ASRS_NEGATIVA = new Achados.Asrs(false, 1);
	private static final Achados.DsmTdah TDAH_ATENDIDO = new Achados.DsmTdah(true, true, "combinada");
	private static final Achados.DsmTdah TDAH_SEM_BE = new Achados.DsmTdah(true, false, "combinada");
	private static final Achados.DsmTdah TDAH_NAO = new Achados.DsmTdah(false, false, null);
	private static final Achados.Aq AQ_ELEVADO = new Achados.Aq(35, true, true);
	private static final Achados.Aq AQ_RASTREIO = new Achados.Aq(28, true, false);
	private static final Achados.Aq AQ_BAIXO = new Achados.Aq(15, false, false);
	private static final Achados.DsmTea TEA_ATENDIDO = new Achados.DsmTea(true, true);
	private static final Achados.DsmTea TEA_NAO = new Achados.DsmTea(false, false);
	private static final Achados.Wechsler AH_QIT = new Achados.Wechsler(true, true, 10, false);
	private static final Achados.Wechsler AH_QIT_DISCREPANTE = new Achados.Wechsler(true, true, 30, true);
	private static final Achados.Wechsler AH_INDICE = new Achados.Wechsler(false, true, 12, false);
	private static final Achados.Wechsler MEDIO = new Achados.Wechsler(false, false, 8, false);
	private static final Achados.Wechsler MEDIO_DISCREPANTE = new Achados.Wechsler(false, false, 25, true);

	private Grau grau(PreDiagnostico p, Condicao c) {
		return p.hipoteses().get(c).grau();
	}

	private boolean temAlerta(PreDiagnostico p, TipoAlerta tipo) {
		return p.alertas().stream().anyMatch(a -> a.tipo() == tipo);
	}

	@Test
	void semInstrumentosTudoSemDados() {
		PreDiagnostico p = motor.avaliar(Achados.vazio());
		for (Condicao c : Condicao.values()) {
			assertEquals(Grau.SEM_DADOS, grau(p, c));
		}
		assertTrue(p.combinacoes().isEmpty());
		assertTrue(p.alertas().isEmpty());
	}

	// TDAH

	@Test
	void criteriosDsmAtendidosSaoCompativeis() {
		assertEquals(Grau.COMPATIVEL, grau(motor.avaliar(Achados.vazio().comDsmTdah(TDAH_ATENDIDO)), Condicao.TDAH));
	}

	@Test
	void asrsPositivaIsoladaSaoIndicios() {
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(Achados.vazio().comAsrs(ASRS_POSITIVA)), Condicao.TDAH));
	}

	@Test
	void asrsNegativaIsoladaSemIndicios() {
		assertEquals(Grau.SEM_INDICIOS, grau(motor.avaliar(Achados.vazio().comAsrs(ASRS_NEGATIVA)), Condicao.TDAH));
	}

	@Test
	void sintomasSemCriteriosBaESaoIndicios() {
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(Achados.vazio().comDsmTdah(TDAH_SEM_BE)), Condicao.TDAH));
	}

	@Test
	void rastreioPositivoNaoConfirmadoContinuaComoIndicio() {
		Achados a = Achados.vazio().comAsrs(ASRS_POSITIVA).comDsmTdah(TDAH_NAO);
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(a), Condicao.TDAH));
	}

	@Test
	void registroClinicoNegativoComRastreioNegativoSemIndicios() {
		Achados a = Achados.vazio().comAsrs(ASRS_NEGATIVA).comDsmTdah(TDAH_NAO);
		assertEquals(Grau.SEM_INDICIOS, grau(motor.avaliar(a), Condicao.TDAH));
	}

	@Test
	void evidenciasListamCadaInstrumentoAplicado() {
		Achados a = Achados.vazio().comAsrs(ASRS_POSITIVA).comDsmTdah(TDAH_ATENDIDO);
		assertEquals(2, motor.avaliar(a).hipoteses().get(Condicao.TDAH).evidencias().size());
	}

	// TEA

	@Test
	void aqElevadoIsoladoSaoIndicios() {
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(Achados.vazio().comAq(AQ_ELEVADO)), Condicao.TEA));
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(Achados.vazio().comAq(AQ_RASTREIO)), Condicao.TEA));
	}

	@Test
	void aqBaixoIsoladoSemIndicios() {
		assertEquals(Grau.SEM_INDICIOS, grau(motor.avaliar(Achados.vazio().comAq(AQ_BAIXO)), Condicao.TEA));
	}

	@Test
	void criteriosTeaAtendidosSaoCompativeis() {
		assertEquals(Grau.COMPATIVEL, grau(motor.avaliar(Achados.vazio().comDsmTea(TEA_ATENDIDO)), Condicao.TEA));
	}

	@Test
	void nucleoTeaSemCaESaoIndicios() {
		Achados a = Achados.vazio().comDsmTea(new Achados.DsmTea(true, false));
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(a), Condicao.TEA));
	}

	// AH

	@Test
	void criterioPsicometricoECompativel() {
		assertEquals(Grau.COMPATIVEL, grau(motor.avaliar(Achados.vazio().comWechsler(AH_QIT)), Condicao.AH));
	}

	@Test
	void indiceElevadoSaoIndicios() {
		assertEquals(Grau.INDICIOS, grau(motor.avaliar(Achados.vazio().comWechsler(AH_INDICE)), Condicao.AH));
	}

	@Test
	void escoresMediosSemIndicios() {
		assertEquals(Grau.SEM_INDICIOS, grau(motor.avaliar(Achados.vazio().comWechsler(MEDIO)), Condicao.AH));
	}

	// Combinações

	@Test
	void condicaoIsoladaNaoGeraCombinacao() {
		assertTrue(motor.avaliar(Achados.vazio().comDsmTdah(TDAH_ATENDIDO)).combinacoes().isEmpty());
	}

	@Test
	void ahETdahCompativeisSaoDuplaExcepcionalidadeCompativel() {
		PreDiagnostico p = motor.avaliar(Achados.vazio().comWechsler(AH_QIT).comDsmTdah(TDAH_ATENDIDO));
		assertEquals(1, p.combinacoes().size());
		HipoteseCombinada c = p.combinacoes().get(0);
		assertEquals(List.of(Condicao.AH, Condicao.TDAH), c.condicoes());
		assertTrue(c.compativel());
		assertTrue(c.referencias().contains(Referencia.REIS_2014));
	}

	@Test
	void combinacaoComIndicioEHipotese() {
		PreDiagnostico p = motor.avaliar(Achados.vazio().comWechsler(AH_INDICE).comDsmTdah(TDAH_ATENDIDO));
		assertFalse(p.combinacoes().get(0).compativel());
	}

	@Test
	void tdahETeaCitamCoocorrencia() {
		PreDiagnostico p = motor.avaliar(Achados.vazio().comDsmTdah(TDAH_ATENDIDO).comAq(AQ_ELEVADO));
		HipoteseCombinada c = p.combinacoes().get(0);
		assertEquals(List.of(Condicao.TDAH, Condicao.TEA), c.condicoes());
		assertTrue(c.referencias().contains(Referencia.LAI_2019));
	}

	@Test
	void tresCondicoesGeramUmaCombinacaoTripla() {
		PreDiagnostico p = motor.avaliar(
				Achados.vazio().comWechsler(AH_QIT).comDsmTdah(TDAH_ATENDIDO).comDsmTea(TEA_ATENDIDO));
		assertEquals(1, p.combinacoes().size());
		assertEquals(List.of(Condicao.AH, Condicao.TDAH, Condicao.TEA), p.combinacoes().get(0).condicoes());
	}

	// Alertas

	@Test
	void discrepanciaCognitivaGeraAlerta() {
		assertTrue(temAlerta(motor.avaliar(Achados.vazio().comWechsler(MEDIO_DISCREPANTE)),
				TipoAlerta.DISCREPANCIA_COGNITIVA));
		assertFalse(temAlerta(motor.avaliar(Achados.vazio().comWechsler(MEDIO)), TipoAlerta.DISCREPANCIA_COGNITIVA));
	}

	@Test
	void ahDiscrepanteSemIndicioDeTdahSugereMascaramento() {
		assertTrue(temAlerta(motor.avaliar(Achados.vazio().comWechsler(AH_QIT_DISCREPANTE)),
				TipoAlerta.POSSIVEL_MASCARAMENTO_TDAH));
		assertTrue(temAlerta(motor.avaliar(Achados.vazio().comWechsler(AH_QIT_DISCREPANTE).comAsrs(ASRS_NEGATIVA)),
				TipoAlerta.POSSIVEL_MASCARAMENTO_TDAH));
	}

	@Test
	void mascaramentoNaoApareceSeTdahJaTemIndicios() {
		Achados a = Achados.vazio().comWechsler(AH_QIT_DISCREPANTE).comAsrs(ASRS_POSITIVA);
		assertFalse(temAlerta(motor.avaliar(a), TipoAlerta.POSSIVEL_MASCARAMENTO_TDAH));
	}

	@Test
	void mascaramentoExigeIndicioDeAh() {
		assertFalse(temAlerta(motor.avaliar(Achados.vazio().comWechsler(MEDIO_DISCREPANTE)),
				TipoAlerta.POSSIVEL_MASCARAMENTO_TDAH));
	}

	@Test
	void rastreioDeTdahNaoConfirmadoEmPessoaComAh() {
		Achados a = Achados.vazio().comWechsler(AH_QIT).comAsrs(ASRS_POSITIVA).comDsmTdah(TDAH_NAO);
		assertTrue(temAlerta(motor.avaliar(a), TipoAlerta.RASTREIO_TDAH_NAO_CONFIRMADO_COM_AH));
		Achados semAh = Achados.vazio().comWechsler(MEDIO).comAsrs(ASRS_POSITIVA).comDsmTdah(TDAH_NAO);
		assertFalse(temAlerta(motor.avaliar(semAh), TipoAlerta.RASTREIO_TDAH_NAO_CONFIRMADO_COM_AH));
	}

	@Test
	void rastreioDeTeaNaoConfirmadoEmPessoaComAhCitaCamuflagem() {
		Achados a = Achados.vazio().comWechsler(AH_QIT).comAq(AQ_ELEVADO).comDsmTea(TEA_NAO);
		PreDiagnostico p = motor.avaliar(a);
		assertTrue(temAlerta(p, TipoAlerta.RASTREIO_TEA_NAO_CONFIRMADO_COM_AH));
		assertTrue(p.alertas().stream().filter(x -> x.tipo() == TipoAlerta.RASTREIO_TEA_NAO_CONFIRMADO_COM_AH)
				.anyMatch(x -> x.referencias().contains(Referencia.HULL_2017)));
	}

	@Test
	void aqAcimaDoCorteEmPessoaComAhPedeCautela() {
		assertTrue(temAlerta(motor.avaliar(Achados.vazio().comWechsler(AH_INDICE).comAq(AQ_RASTREIO)),
				TipoAlerta.AQ_ELEVADO_COM_AH));
		assertFalse(temAlerta(motor.avaliar(Achados.vazio().comAq(AQ_RASTREIO)), TipoAlerta.AQ_ELEVADO_COM_AH));
	}

	@Test
	void todaSaidaCitaReferencia() {
		PreDiagnostico p = motor.avaliar(Achados.vazio().comAsrs(ASRS_POSITIVA).comDsmTdah(TDAH_NAO)
				.comAq(AQ_ELEVADO).comDsmTea(TEA_NAO).comWechsler(AH_QIT_DISCREPANTE));
		p.hipoteses().values().forEach(h -> h.evidencias().forEach(e -> assertNotNull(e.referencia(), e.texto())));
		p.combinacoes().forEach(c -> assertFalse(c.referencias().isEmpty(), c.texto()));
		p.alertas().forEach(a -> assertFalse(a.referencias().isEmpty(), a.texto()));
		assertFalse(p.alertas().isEmpty());
	}
}
