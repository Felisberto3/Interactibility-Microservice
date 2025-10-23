package api.tchiiwa.microservice.imports.user.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.imports.user.application.dtos.UserCreateRequestDto;
import api.tchiiwa.microservice.imports.user.application.services.UserService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("user")
public class CreateUserController {
    private UserService userservice;

    @Inject
    public CreateUserController(UserService userservice) {
        this.userservice = userservice;
    }

    @Path("create")
    @POST
    public void create(@Valid() @Body() UserCreateRequestDto dto) {
        // this.userservice.create(dto);
    }
}
