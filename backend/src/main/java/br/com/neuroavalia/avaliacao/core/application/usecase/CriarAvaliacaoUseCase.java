package br.com.neuroavalia.avaliacao.core.application.usecase;

import java.time.Clock;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.application.usecase.input.CriarAvaliacao;
import br.com.neuroavalia.avaliacao.core.domain.model.Avaliacao;
import br.com.neuroavalia.avaliacao.core.domain.model.Paciente;
import br.com.neuroavalia.shared.core.application.usecase.UseCase;

public class CriarAvaliacaoUseCase implements UseCase<CriarAvaliacao, Avaliacao> {

	private final AvaliacaoRepository repository;
	private final Clock clock;

	public CriarAvaliacaoUseCase(AvaliacaoRepository repository, Clock clock) {
		this.repository = repository;
		this.clock = clock;
	}

	@Override
	public Avaliacao execute(CriarAvaliacao input) {
		Avaliacao avaliacao = Avaliacao.nova(UUID.randomUUID(),
				new Paciente(input.identificadorPaciente(), input.dataNascimento()), input.observacoes(),
				clock.instant());
		return repository.salvar(avaliacao);
	}
}
