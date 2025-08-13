package api.tchiiwa.microservice.imports.course.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.imports.course.application.dtos.CreateCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.dtos.PaginatedCourseDto;
import api.tchiiwa.microservice.imports.course.application.dtos.PaginationCourseRequestDto;
import api.tchiiwa.microservice.imports.course.application.services.CourseServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("course")
public class GetCoursesController {
    private CourseServices courseServices;

    @Inject
    public GetCoursesController(CourseServices courseServices) {
        this.courseServices = courseServices;
    }

    @Path("all")
    @GET
    public PaginatedCourseDto getAll(@Valid() @BeanParam PaginationCourseRequestDto dto) {
        return this.courseServices.findAll(dto);
    }
}
