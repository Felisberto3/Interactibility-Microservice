package api.tchiiwa.microservice.imports.course.adapters.rest.exceptions;

import api.tchiiwa.microservice.imports.course.domain.exceptions.CourseIdNotValidException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class CourseIdNotValidExceptionMapper implements ExceptionMapper<CourseIdNotValidException> {
    @Override
    public Response toResponse(CourseIdNotValidException exception) {
        return Response
                .status(Response.Status.NOT_ACCEPTABLE)
                .entity(new ErrorResponseDTO("COURSE_ID_NOT_VALID", exception.getMessage()))
                .build();
    }
}
