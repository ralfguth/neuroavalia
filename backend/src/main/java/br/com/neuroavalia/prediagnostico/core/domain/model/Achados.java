package br.com.neuroavalia.prediagnostico.core.domain.model;

/**
 * Entrada do motor: o que cada instrumento concluído indicou. Campo nulo significa instrumento não aplicado ou
 * incompleto. É traduzido do contexto Instrumento pela ACL, para o motor não depender dele.
 */
public record Achados(Asrs asrs, Aq aq, DsmTdah dsmTdah, DsmTea dsmTea, Wechsler wechsler) {

	public static Achados vazio() {
		return new Achados(null, null, null, null, null);
	}

	public record Asrs(boolean parteAPositiva, int sombreadosParteA) {
	}

	public record Aq(int pontos, boolean rastreioPositivo, boolean elevado) {
	}

	public record DsmTdah(boolean sintomasSuficientes, boolean atendido, String apresentacao) {
	}

	public record DsmTea(boolean nucleoAtendido, boolean atendido) {
	}

	public record Wechsler(boolean criterioPsicometrico, boolean indiceDeRaciocinioElevado, int discrepancia,
			boolean discrepanciaSignificativa) {
	}

	public Achados comAsrs(Asrs v) {
		return new Achados(v, aq, dsmTdah, dsmTea, wechsler);
	}

	public Achados comAq(Aq v) {
		return new Achados(asrs, v, dsmTdah, dsmTea, wechsler);
	}

	public Achados comDsmTdah(DsmTdah v) {
		return new Achados(asrs, aq, v, dsmTea, wechsler);
	}

	public Achados comDsmTea(DsmTea v) {
		return new Achados(asrs, aq, dsmTdah, v, wechsler);
	}

	public Achados comWechsler(Wechsler v) {
		return new Achados(asrs, aq, dsmTdah, dsmTea, v);
	}
}
