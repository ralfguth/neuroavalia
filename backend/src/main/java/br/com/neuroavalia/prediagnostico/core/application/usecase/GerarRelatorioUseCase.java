package br.com.neuroavalia.prediagnostico.core.application.usecase;

import java.time.Clock;
import java.util.UUID;

import br.com.neuroavalia.prediagnostico.core.application.port.out.FonteDadosAvaliacao;
import br.com.neuroavalia.prediagnostico.core.domain.model.DadosAvaliacao;
import br.com.neuroavalia.prediagnostico.core.domain.model.PreDiagnostico;
import br.com.neuroavalia.prediagnostico.core.domain.model.Relatorio;
import br.com.neuroavalia.prediagnostico.core.domain.service.MotorPreDiagnostico;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;

public class GerarRelatorioUseCase implements UseCase<UUID, Relatorio> {

	private final FonteDadosAvaliacao fonte;
	private final MotorPreDiagnostico motor;
	private final Clock clock;

	public GerarRelatorioUseCase(FonteDadosAvaliacao fonte, MotorPreDiagnostico motor, Clock clock) {
		this.fonte = fonte;
		this.motor = motor;
		this.clock = clock;
	}

	@Override
	public Relatorio execute(UUID avaliacaoId) {
		DadosAvaliacao dados = fonte.buscar(avaliacaoId);
		return new Relatorio(dados, motor.avaliar(dados.achados()), PreDiagnostico.AVISO, clock.instant());
	}
}
