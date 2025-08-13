package api.tchiiwa.microservice.features.comment.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentCreateRequestDto;
import api.tchiiwa.microservice.features.comment.application.services.CommentServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("comment")
public class CreateCommentController {
    private CommentServices commentServices;

    @Inject
    public CreateCommentController(CommentServices commentServices) {
        this.commentServices = commentServices;
    }

    @Path("create")
    @POST
    public void create(@Valid() @Body() CommentCreateRequestDto dto) {
        this.commentServices.create(dto);
    }
}
