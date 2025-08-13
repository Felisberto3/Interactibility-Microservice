package api.tchiiwa.microservice.imports.user.adapters.rest.controllers;

import java.util.List;

import api.tchiiwa.microservice.imports.user.application.dtos.PaginatedUsersResponseDTO;
import api.tchiiwa.microservice.imports.user.application.dtos.PaginationUserRequestDTO;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;
import api.tchiiwa.microservice.imports.user.application.services.UserService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("user")
@Produces(MediaType.APPLICATION_JSON)
public class GetUsersControllers {
    private final UserService userservice;

    @Inject
    public GetUsersControllers(UserService userservice) {
        this.userservice = userservice;
    }

    @Path("all")
    @GET
    public PaginatedUsersResponseDTO getUsers(@Valid() @BeanParam() PaginationUserRequestDTO dto) {
        return this.userservice.getAll(dto);
    }
}
