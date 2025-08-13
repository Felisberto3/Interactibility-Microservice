package api.tchiiwa.microservice.features.share.adapters.rest.controllers;

import java.util.List;

import api.tchiiwa.microservice.features.share.application.dtos.ShareResponseDto;
import api.tchiiwa.microservice.features.share.application.services.ShareService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("share")
public class GetShareByIdController {
    private ShareService shareService;

    @Inject
    public GetShareByIdController(ShareService shareService) {
        this.shareService = shareService;
    }

    @GET
    @Path("get/{id}")
    public ShareResponseDto getById(@PathParam("id") String id) {
        return this.shareService.getShareById(id);
    }
}
