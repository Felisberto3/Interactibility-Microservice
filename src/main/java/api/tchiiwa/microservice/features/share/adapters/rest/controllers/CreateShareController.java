package api.tchiiwa.microservice.features.share.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.features.share.application.dtos.ShareCreateRequestDto;
import api.tchiiwa.microservice.features.share.application.services.ShareService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("share")
public class CreateShareController {
    private ShareService shareService;

    @Inject
    public CreateShareController(ShareService shareService) {
        this.shareService = shareService;
    }

    @POST
    @Path("create")
    public void create(@Valid() @Body() ShareCreateRequestDto dto) {
        this.shareService.create(dto);
    }

}
