package api.tchiiwa.microservice.imports.course.adapters.rest.controllers;

import api.tchiiwa.microservice.imports.course.application.dtos.CourseResponseDto;
import api.tchiiwa.microservice.imports.course.application.services.CourseServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("course")
public class GetCourseByIdController {
    private CourseServices courseServices;

    @Inject
    public GetCourseByIdController(CourseServices courseServices) {
        this.courseServices = courseServices;
    }

    @Path("get/{id}")
    @GET
    public CourseResponseDto getById(@PathParam("id") String id) {
        return this.courseServices.findById(id);
    }
}
