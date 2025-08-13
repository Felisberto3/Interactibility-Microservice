package api.tchiiwa.microservice.imports.course.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.imports.course.application.dtos.UpdateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.services.CourseServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("course")
public class UpdateDeleteCourseController {
    private CourseServices courseServices;

    @Inject
    public UpdateDeleteCourseController(CourseServices courseServices) {
        this.courseServices = courseServices;
    }

    @Path("update/{id}")
    @PUT
    public void delete(@PathParam("id") Long id,
            @Valid @Body() UpdateCourseRequestDto dto) {

        this.courseServices.update(id, dto);
    }
}
