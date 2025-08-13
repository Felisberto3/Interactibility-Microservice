package api.tchiiwa.microservice.features.view.adapters.rest.controllers;

import api.tchiiwa.microservice.features.view.application.dtos.PaginatedViewResponseDto;
import api.tchiiwa.microservice.features.view.application.dtos.PaginationViewRequestDto;
import api.tchiiwa.microservice.features.view.application.services.ViewServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("view")
@Produces(MediaType.APPLICATION_JSON)
public class GetViewsController {
    private ViewServices viewServices;

    @Inject
    public GetViewsController(ViewServices viewServices) {
        this.viewServices = viewServices;
    }

    @GET
    @Path("all")
    public PaginatedViewResponseDto getAll(
            @BeanParam() PaginationViewRequestDto dto) {
        return this.viewServices.getAll(dto);
    }
}
