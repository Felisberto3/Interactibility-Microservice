package api.tchiiwa.microservice.features.comment.adapters.rest.exceptions;

import api.tchiiwa.microservice.features.comment.domain.exceptions.CommentNotValidException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class CommentNotValidExceptionMapper implements ExceptionMapper<CommentNotValidException> {
    @Override
    public Response toResponse(CommentNotValidException exception) {
        return Response
                .status(Response.Status.NOT_FOUND)
                .entity(new ErrorResponseDTO("COMMENT_ID_NOT_VALID", exception.getMessage()))
                .build();
    }
}
