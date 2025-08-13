package api.tchiiwa.microservice.features.share.adapters.rest.exceptions;

import api.tchiiwa.microservice.features.share.domain.exceptions.ShareNotFoundException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class ShareNotFoundExceptionMapper implements ExceptionMapper<ShareNotFoundException> {

    @Override
    public Response toResponse(ShareNotFoundException exception) {
        return Response
                .status(Response.Status.NOT_FOUND)
                .entity(new ErrorResponseDTO("SHARE_NOT_FOUND", exception.getMessage()))
                .build();
    }

}
