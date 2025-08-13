package api.tchiiwa.microservice.features.view.adapters.rest.exceptions;

import api.tchiiwa.microservice.features.view.domain.exceptions.ViewIdNotValidException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class ViewIdNotValidExceptionMapper implements ExceptionMapper<ViewIdNotValidException> {
    @Override
    public Response toResponse(ViewIdNotValidException exception) {
        return Response
                .status(Response.Status.NOT_ACCEPTABLE)
                .entity(new ErrorResponseDTO("VIEW_ID_NOT_VALID", exception.getMessage()))
                .build();
    }
}
