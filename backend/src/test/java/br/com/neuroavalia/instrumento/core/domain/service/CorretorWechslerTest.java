package br.com.neuroavalia.instrumento.core.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import br.com.neuroavalia.instrumento.core.domain.model.ClassificacaoAh;
import br.com.neuroavalia.instrumento.core.domain.model.ResultadoWechsler;

/**
 * Critério psicométrico de AH: QIT ou GAI de 130 ou mais (2 DP). Discrepância significativa: 23 pontos (1,5 DP)
 * entre o maior índice de raciocínio (ICV, IOP) e o menor de eficiência (IMO, IVP), conforme Rimm, Gilman e
 * Silverman (2008).
 *
 * Estado vermelho: CorretorWechsler.corrigir lança UnsupportedOperationException.
 */
class CorretorWechslerTest {

	private final CorretorWechsler corretor = new CorretorWechsler();

	private static Respostas escores(int qit, int icv, int iop, int imo, int ivp) {
		return Respostas.novas().campo("qit", qit).campo("icv", icv).campo("iop", iop).campo("imo", imo)
				.campo("ivp", ivp);
	}

	@Test
	void qitDe130AtendeCriterio() {
		ResultadoWechsler r = corretor.corrigir(escores(130, 128, 130, 125, 120).mapa());
		assertEquals(ClassificacaoAh.CRITERIO_PSICOMETRICO_ATENDIDO, r.classificacaoAh());
	}

	@Test
	void gaiAtendeQuandoQitFicaAbaixo() {
		ResultadoWechsler r = corretor.corrigir(escores(124, 138, 128, 105, 100).campo("gai", 133).mapa());
		assertEquals(ClassificacaoAh.CRITERIO_PSICOMETRICO_ATENDIDO, r.classificacaoAh());
	}

	@Test
	void indiceDeRaciocinioElevadoComQitAbaixo() {
		ResultadoWechsler r = corretor.corrigir(escores(122, 135, 120, 105, 100).mapa());
		assertEquals(ClassificacaoAh.INDICE_DE_RACIOCINIO_ELEVADO, r.classificacaoAh());
	}

	@Test
	void semElevacaoNaoAtende() {
		ResultadoWechsler r = corretor.corrigir(escores(115, 120, 118, 110, 108).mapa());
		assertEquals(ClassificacaoAh.NAO_ATENDIDO, r.classificacaoAh());
	}

	@Test
	void discrepanciaUsaMaiorRaciocinioMenosMenorEficiencia() {
		ResultadoWechsler r = corretor.corrigir(escores(120, 135, 128, 110, 105).mapa());
		assertEquals(30, r.discrepancia());
		assertTrue(r.discrepanciaSignificativa());
	}

	@Test
	void limiteDaDiscrepancia() {
		assertFalse(corretor.corrigir(escores(120, 125, 120, 103, 110).mapa()).discrepanciaSignificativa());
		assertTrue(corretor.corrigir(escores(120, 125, 120, 102, 110).mapa()).discrepanciaSignificativa());
	}

	@Test
	void faltandoIndiceObrigatorioNaoClassifica() {
		ResultadoWechsler r = corretor.corrigir(Respostas.novas().campo("qit", 140).mapa());
		assertFalse(r.resumo().completo());
		assertNull(r.classificacaoAh());
		assertNull(r.discrepancia());
	}
}
