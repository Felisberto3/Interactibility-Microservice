package api.tchiiwa.microservice.features.share.adapters.rest.controllers;

import api.tchiiwa.microservice.features.share.application.services.ShareService;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("share")
public class DeleteShareByIdController {
    private ShareService shareService;

    @Inject
    public DeleteShareByIdController(ShareService shareService) {
        this.shareService = shareService;
    }

    @DELETE
    @Path("delete/{id}")
    public void delete(@PathParam("id") Long id) {
        this.shareService.delete(id);
    }
}
