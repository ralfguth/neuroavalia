package br.com.neuroavalia.avaliacao.adapter.in.rest;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import br.com.neuroavalia.avaliacao.adapter.in.rest.dto.AvaliacaoDTO;
import br.com.neuroavalia.avaliacao.adapter.in.rest.dto.NovaAvaliacaoDTO;
import br.com.neuroavalia.avaliacao.adapter.in.rest.dto.RespostasDTO;
import br.com.neuroavalia.avaliacao.core.application.usecase.BuscarAvaliacaoUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.CriarAvaliacaoUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.ListarAvaliacoesUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.RegistrarRespostasUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.RemoverAvaliacaoUseCase;
import br.com.neuroavalia.avaliacao.core.application.usecase.input.CriarAvaliacao;
import br.com.neuroavalia.avaliacao.core.application.usecase.input.RegistrarRespostas;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/avaliacoes")
public class AvaliacaoResource {

	private final CriarAvaliacaoUseCase criar;
	private final BuscarAvaliacaoUseCase buscar;
	private final ListarAvaliacoesUseCase listar;
	private final RegistrarRespostasUseCase registrar;
	private final RemoverAvaliacaoUseCase remover;

	public AvaliacaoResource(CriarAvaliacaoUseCase criar, BuscarAvaliacaoUseCase buscar,
			ListarAvaliacoesUseCase listar, RegistrarRespostasUseCase registrar, RemoverAvaliacaoUseCase remover) {
		this.criar = criar;
		this.buscar = buscar;
		this.listar = listar;
		this.registrar = registrar;
		this.remover = remover;
	}

	@POST
	public Response criar(NovaAvaliacaoDTO dto) {
		AvaliacaoDTO criada = AvaliacaoDTO.de(criar.execute(
				new CriarAvaliacao(dto.identificadorPaciente(), dto.dataNascimento(), dto.observacoes())));
		return Response.created(URI.create("/api/v1/avaliacoes/" + criada.id())).entity(criada).build();
	}

	@GET
	public List<AvaliacaoDTO> listar() {
		return listar.execute().stream().map(AvaliacaoDTO::de).toList();
	}

	@GET
	@Path("/{id}")
	public AvaliacaoDTO buscar(@PathParam("id") UUID id) {
		return AvaliacaoDTO.de(buscar.execute(id));
	}

	@PUT
	@Path("/{id}/aplicacoes/{instrumentoId}")
	public AvaliacaoDTO registrar(@PathParam("id") UUID id, @PathParam("instrumentoId") String instrumentoId,
			RespostasDTO dto) {
		Map<String, Integer> respostas = dto == null || dto.respostas() == null ? Map.of() : dto.respostas();
		return AvaliacaoDTO.de(registrar.execute(new RegistrarRespostas(id, instrumentoId, respostas)));
	}

	@DELETE
	@Path("/{id}")
	public Response remover(@PathParam("id") UUID id) {
		remover.execute(id);
		return Response.noContent().build();
	}
}
