package api.tchiiwa.microservice.features.comment.adapters.rest.controllers;

import org.apache.camel.Body;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.dtos.PaginatedCommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.dtos.PaginationCommentRequestDto;
import api.tchiiwa.microservice.features.comment.application.services.CommentServices;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("comment")
public class GetCommentsController {
    private CommentServices commentServices;

    @Inject
    public GetCommentsController(CommentServices commentServices) {
        this.commentServices = commentServices;
    }

    @Path("all")
    @GET
    public PaginatedCommentResponseDto getById(@Valid() @BeanParam() PaginationCommentRequestDto dto) {
        return this.commentServices.getAll(dto);
    }
}
