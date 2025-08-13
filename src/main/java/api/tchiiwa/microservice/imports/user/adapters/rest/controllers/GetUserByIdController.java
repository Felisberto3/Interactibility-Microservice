package api.tchiiwa.microservice.imports.user.adapters.rest.controllers;

import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;
import api.tchiiwa.microservice.imports.user.application.services.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("user")
public class GetUserByIdController {
    private final UserService userService;

    @Inject
    public GetUserByIdController(UserService userService) {
        this.userService = userService;
    }

    @GET
    @Path("get/{id}")
    public UserResponseDto createUser(
            @PathParam("id") String id) {
        return this.userService.getUserById(id);
    }
}
