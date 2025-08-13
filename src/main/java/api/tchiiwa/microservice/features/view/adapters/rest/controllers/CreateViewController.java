package api.tchiiwa.microservice.features.view.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.features.view.application.dtos.ViewCreateRequestDto;
import api.tchiiwa.microservice.features.view.application.services.ViewServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Produces(MediaType.APPLICATION_JSON)
@Path("view")
public class CreateViewController {

    private ViewServices viewServices;

    @Inject
    public CreateViewController(ViewServices viewServices) {
        this.viewServices = viewServices;
    }

    @POST
    @Path("create")
    public void create(@Valid() @Body() ViewCreateRequestDto dto) {
        this.viewServices.create(dto);
    }
}
