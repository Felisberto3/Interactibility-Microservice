package api.tchiiwa.microservice.imports.course.adapters.rest.exceptions;

import api.tchiiwa.microservice.imports.course.domain.exceptions.CourseNotFoundException;
import api.tchiiwa.microservice.root.shared.dtos.ErrorResponseDTO;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class CourseNotFoundExceptionMapper implements ExceptionMapper<CourseNotFoundException> {
    @Override
    public Response toResponse(CourseNotFoundException exception) {
        return Response
                .status(Response.Status.NOT_FOUND)
                .entity(new ErrorResponseDTO("COURSE_NOT_FOUND", exception.getMessage()))
                .build();
    }
}