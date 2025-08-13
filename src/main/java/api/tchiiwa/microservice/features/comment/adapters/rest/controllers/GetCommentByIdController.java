package api.tchiiwa.microservice.features.comment.adapters.rest.controllers;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.services.CommentServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("comment")
public class GetCommentByIdController {
    private CommentServices commentServices;

    @Inject
    public GetCommentByIdController(CommentServices commentServices) {
        this.commentServices = commentServices;
    }

    @Path("get/{id}")
    @GET
    public CommentResponseDto getById(@PathParam("id") String id) {
        return this.commentServices.getById(id);
    }
}
