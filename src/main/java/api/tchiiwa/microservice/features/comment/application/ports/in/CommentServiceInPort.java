package api.tchiiwa.microservice.features.comment.application.ports.in;

import api.tchiiwa.microservice.features.comment.application.dtos.CommentCreateRequestDto;
import api.tchiiwa.microservice.features.comment.application.dtos.CommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.dtos.CommentUpdateRequestDto;
import api.tchiiwa.microservice.features.comment.application.dtos.PaginatedCommentResponseDto;
import api.tchiiwa.microservice.features.comment.application.dtos.PaginationCommentRequestDto;

public interface CommentServiceInPort {
    void create(CommentCreateRequestDto dto);

    void update(Long id, CommentUpdateRequestDto dto);

    void delete(Long id);

    PaginatedCommentResponseDto getAll(PaginationCommentRequestDto dto);

    CommentResponseDto getById(String id);

}
