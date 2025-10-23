package api.tchiiwa.microservice.imports.course.adapters.rest.controllers;

import api.tchiiwa.microservice.imports.course.application.services.CourseServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("course")
public class DeleteCourseController {
    private CourseServices courseServices;

    @Inject
    public DeleteCourseController(CourseServices courseServices) {
        this.courseServices = courseServices;
    }

    @Path("delete/{id}")
    @DELETE
    public void delete(@PathParam("id") Long id) {
        // this.courseServices.delete(id);
    }
}
