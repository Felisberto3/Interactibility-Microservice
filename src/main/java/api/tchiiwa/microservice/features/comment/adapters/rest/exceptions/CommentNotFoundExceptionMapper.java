package api.tchiiwa.microservice.features.comment.adapters.rest.exceptions;

import api.tchiiwa.microservice.features.comment.domain.exceptions.CommentNotFoundException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class CommentNotFoundExceptionMapper implements ExceptionMapper<CommentNotFoundException> {
    @Override
    public Response toResponse(CommentNotFoundException exception) {
        return Response
                .status(Response.Status.NOT_FOUND)
                .entity(new ErrorResponseDTO("COMMENT_NOT_FOUND", exception.getMessage()))
                .build();
    }
}
