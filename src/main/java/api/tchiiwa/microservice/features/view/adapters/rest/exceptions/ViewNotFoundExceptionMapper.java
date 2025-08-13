package api.tchiiwa.microservice.features.view.adapters.rest.exceptions;

import api.tchiiwa.microservice.features.view.domain.exceptions.ViewNotFoundException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class ViewNotFoundExceptionMapper implements ExceptionMapper<ViewNotFoundException> {

    @Override
    public Response toResponse(ViewNotFoundException exception) {
        return Response
                .status(Response.Status.NOT_FOUND)
                .entity(new ErrorResponseDTO("VIEW_NOT_FOUND", exception.getMessage()))
                .build();
    }

}
