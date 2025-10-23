package api.tchiiwa.microservice.imports.user.adapters.rest.controllers;

import api.tchiiwa.microservice.imports.user.application.services.UserService;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("user")
public class DeleteUserByIdController {
    private UserService service;

    @Inject
    public DeleteUserByIdController(UserService service) {
        this.service = service;
    }

    @DELETE
    @Path("delete/{id}")
    public void deleteById(@PathParam("id") Long id) {
        // this.service.deleteUser(id);
    }

}
