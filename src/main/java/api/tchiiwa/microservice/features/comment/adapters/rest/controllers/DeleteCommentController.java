package api.tchiiwa.microservice.features.comment.adapters.rest.controllers;

import api.tchiiwa.microservice.features.comment.application.services.CommentServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("comment")
public class DeleteCommentController {
    private CommentServices commentServices;

    @Inject
    public DeleteCommentController(CommentServices commentServices) {
        this.commentServices = commentServices;
    }

    @Path("delete/{id}")
    @DELETE
    public void deleteById(@PathParam("id") Long id) {
        this.commentServices.delete(id);
        System.out.println("Passou last function");
    }
}
