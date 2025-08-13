package api.tchiiwa.microservice.features.view.adapters.rest.controllers;

import api.tchiiwa.microservice.features.view.application.services.ViewServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("view")
public class DeleteViewController {

    private ViewServices viewServices;

    @Inject
    public DeleteViewController(ViewServices viewServices) {
        this.viewServices = viewServices;
    }

    @DELETE
    @Path("delete/{id}")
    public void create(@PathParam("id") Long id) {
        this.viewServices.deleteView(id);
    }
}
