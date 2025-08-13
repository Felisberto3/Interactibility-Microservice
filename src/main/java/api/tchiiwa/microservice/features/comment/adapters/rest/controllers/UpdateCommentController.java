package api.tchiiwa.microservice.features.comment.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentUpdateRequestDto;
import api.tchiiwa.microservice.features.comment.application.services.CommentServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("comment")
public class UpdateCommentController {
    private CommentServices commentServices;

    @Inject
    public UpdateCommentController(CommentServices commentServices) {
        this.commentServices = commentServices;
    }

    @Path("update/{id}")
    @PUT
    public void updateComment(
            @PathParam("id") Long id,
            @Valid() @Body() CommentUpdateRequestDto dto) {

        this.commentServices.update(id, dto);
    }
}
