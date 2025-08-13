package api.tchiiwa.microservice.features.share.adapters.rest.controllers;

import api.tchiiwa.microservice.features.share.application.dtos.SharePaginatedResposeDto;
import api.tchiiwa.microservice.features.share.application.dtos.SharePaginationRequestDto;
import api.tchiiwa.microservice.features.share.application.services.ShareService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("share")
public class GetSharesController {
    private ShareService shareService;

    @Inject
    public GetSharesController(ShareService shareService) {
        this.shareService = shareService;
    }

    @GET
    @Path("all")
    public SharePaginatedResposeDto getAll(
            @Valid() @BeanParam() SharePaginationRequestDto dto) {
        return this.shareService.getAll(dto);
    }
}
