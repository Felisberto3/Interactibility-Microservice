package api.tchiiwa.microservice.imports.course.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.services.CourseServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("course")
public class CreateCourseController {
    private CourseServices courseServices;

    @Inject
    public CreateCourseController(CourseServices courseServices) {
        this.courseServices = courseServices;
    }

    @Path("create")
    @POST
    public void create(@Valid @Body() CreateCourseRequestDto dto) {
        // this.courseServices.create(dto);
    }
}
