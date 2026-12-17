package br.com.neuroavalia.instrumento.adapter.in.rest;

import java.util.List;
import java.util.Map;

import br.com.neuroavalia.instrumento.adapter.in.rest.dto.InstrumentoDTO;
import br.com.neuroavalia.instrumento.adapter.in.rest.dto.InstrumentoResumoDTO;
import br.com.neuroavalia.instrumento.adapter.in.rest.dto.ResultadoCorrecaoDTO;
import br.com.neuroavalia.instrumento.core.application.usecase.BuscarInstrumentoUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.CorrigirInstrumentoUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.ListarInstrumentosUseCase;
import br.com.neuroavalia.instrumento.core.application.usecase.input.CorrigirInstrumento;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/api/v1/instrumentos")
public class InstrumentoResource {

	private final ListarInstrumentosUseCase listar;
	private final BuscarInstrumentoUseCase buscar;
	private final CorrigirInstrumentoUseCase corrigir;

	public InstrumentoResource(ListarInstrumentosUseCase listar, BuscarInstrumentoUseCase buscar,
			CorrigirInstrumentoUseCase corrigir) {
		this.listar = listar;
		this.buscar = buscar;
		this.corrigir = corrigir;
	}

	@GET
	public List<InstrumentoResumoDTO> listar() {
		return listar.execute().stream().map(InstrumentoResumoDTO::de).toList();
	}

	@GET
	@Path("/{id}")
	public InstrumentoDTO buscar(@PathParam("id") String id) {
		return InstrumentoDTO.de(buscar.execute(id));
	}

	/** Correção avulsa, sem gravar nada. */
	@POST
	@Path("/{id}/correcao")
	public ResultadoCorrecaoDTO corrigir(@PathParam("id") String id, Map<String, Integer> respostas) {
		return ResultadoCorrecaoDTO.de(corrigir.execute(new CorrigirInstrumento(id, respostas)).resumo());
	}
}
