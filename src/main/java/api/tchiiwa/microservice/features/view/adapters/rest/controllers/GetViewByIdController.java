package api.tchiiwa.microservice.features.view.adapters.rest.controllers;

import api.tchiiwa.microservice.features.view.application.dtos.ViewResponseDto;
import api.tchiiwa.microservice.features.view.application.services.ViewServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("view")
public class GetViewByIdController {
    private ViewServices viewServices;

    @Inject
    public GetViewByIdController(ViewServices viewServices) {
        this.viewServices = viewServices;
    }

    @GET
    @Path("get/{id}")
    public ViewResponseDto create(@PathParam("id") String id) {
        return this.viewServices.getViewById(id);
    }
}
