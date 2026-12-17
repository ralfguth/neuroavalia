package br.com.neuroavalia.prediagnostico.adapter.in.rest;

import java.util.UUID;

import br.com.neuroavalia.prediagnostico.adapter.in.rest.dto.RelatorioDTO;
import br.com.neuroavalia.prediagnostico.core.application.usecase.GerarRelatorioUseCase;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/api/v1/relatorios")
public class RelatorioResource {

	private final GerarRelatorioUseCase gerar;

	public RelatorioResource(GerarRelatorioUseCase gerar) {
		this.gerar = gerar;
	}

	@GET
	@Path("/{avaliacaoId}")
	public RelatorioDTO gerar(@PathParam("avaliacaoId") UUID avaliacaoId) {
		return RelatorioDTO.de(gerar.execute(avaliacaoId));
	}
}
