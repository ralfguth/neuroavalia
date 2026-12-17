package br.com.neuroavalia.avaliacao.adapter.wiring;

import java.time.Clock;

import br.com.neuroavalia.avaliacao.core.application.port.out.AvaliacaoRepository;
import br.com.neuroavalia.avaliacao.core.application.port.out.ValidadorRespostas;
import br.com.neuroavalia.avaliacao.core.application.usecase.BuscarAvaliacaoUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.CriarAvaliacaoUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.ListarAvaliacoesUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.RegistrarRespostasUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.RemoverAvaliacaoUseCase;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;

/** Wiring CDI para instanciar os casos de uso do contexto Avaliação sem anotar o core. */
@Singleton
public class AvaliacaoUseCaseWiring {

	@Produces
	@Singleton
	public CriarAvaliacaoUseCase criarAvaliacaoUseCase(AvaliacaoRepository repository, Clock clock) {
		return new CriarAvaliacaoUseCase(repository, clock);
	}

	@Produces
	@Singleton
	public BuscarAvaliacaoUseCase buscarAvaliacaoUseCase(AvaliacaoRepository repository) {
		return new BuscarAvaliacaoUseCase(repository);
	}

	@Produces
	@Singleton
	public ListarAvaliacoesUseCase listarAvaliacoesUseCase(AvaliacaoRepository repository) {
		return new ListarAvaliacoesUseCase(repository);
	}

	@Produces
	@Singleton
	public RegistrarRespostasUseCase registrarRespostasUseCase(BuscarAvaliacaoUseCase buscar,
			ValidadorRespostas validador, AvaliacaoRepository repository, Clock clock) {
		return new RegistrarRespostasUseCase(buscar, validador, repository, clock);
	}

	@Produces
	@Singleton
	public RemoverAvaliacaoUseCase removerAvaliacaoUseCase(BuscarAvaliacaoUseCase buscar,
			AvaliacaoRepository repository) {
		return new RemoverAvaliacaoUseCase(buscar, repository);
	}
}
