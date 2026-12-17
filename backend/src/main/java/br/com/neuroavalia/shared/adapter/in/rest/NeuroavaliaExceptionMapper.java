package br.com.neuroavalia.shared.adapter.in.rest;

import br.com.neuroavalia.shared.core.domain.exception.NaoEncontradoException;
import br.com.neuroavalia.shared.core.domain.exception.NeuroavaliaException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NeuroavaliaExceptionMapper implements ExceptionMapper<NeuroavaliaException> {

	@Override
	public Response toResponse(NeuroavaliaException e) {
		Response.Status status = e instanceof NaoEncontradoException
				? Response.Status.NOT_FOUND
				: Response.Status.BAD_REQUEST;
		return Response.status(status)
				.type(MediaType.APPLICATION_JSON)
				.entity(new ErrorResponse(e.getMessage()))
				.build();
	}
}
