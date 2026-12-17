package br.com.neuroavalia.avaliacao.core.application.usecase;

import java.time.Clock;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.application.port.out.ValidadorRespostas;
import br.com.neuroavalia.avaliacao.core.application.usecase.input.RegistrarRespostas;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;

public class RegistrarRespostasUseCase implements UseCase<RegistrarRespostas, Avaliacao> {

	private final BuscarAvaliacaoUseCase buscar;
	private final ValidadorRespostas validador;
	private final AvaliacaoRepository repository;
	private final Clock clock;

	public RegistrarRespostasUseCase(BuscarAvaliacaoUseCase buscar, ValidadorRespostas validador,
			AvaliacaoRepository repository, Clock clock) {
		this.buscar = buscar;
		this.validador = validador;
		this.repository = repository;
		this.clock = clock;
	}

	@Override
	public Avaliacao execute(RegistrarRespostas input) {
		Avaliacao avaliacao = buscar.execute(input.avaliacaoId());
		validador.validar(input.instrumentoId(), input.respostas());
		avaliacao.registrarRespostas(input.instrumentoId(), input.respostas(), clock.instant());
		return repository.salvar(avaliacao);
	}
}
