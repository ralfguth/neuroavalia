package br.com.neuroavalia.prediagnostico.adapter.wiring;

import java.time.Clock;

import br.com.neuroavalia.prediagnostico.core.application.port.out.FonteDadosAvaliacao;
import br.com.neuroavalia.prediagnostico.core.application.usecase.GerarRelatorioUseCase;
import br.com.neuroavalia.prediagnostico.core.domain.service.MotorPreDiagnostico;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;

/** Wiring CDI para instanciar os casos de uso do contexto Pré-diagnóstico sem anotar o core. */
@Singleton
public class PreDiagnosticoUseCaseWiring {

	@Produces
	@Singleton
	public MotorPreDiagnostico motorPreDiagnostico() {
		return new MotorPreDiagnostico();
	}

	@Produces
	@Singleton
	public GerarRelatorioUseCase gerarRelatorioUseCase(FonteDadosAvaliacao fonte, MotorPreDiagnostico motor,
			Clock clock) {
		return new GerarRelatorioUseCase(fonte, motor, clock);
	}
}
