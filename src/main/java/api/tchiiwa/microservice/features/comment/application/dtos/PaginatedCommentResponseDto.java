package api.tchiiwa.microservice.features.comment.application.dtos;

import java.util.List;

import api.tchiiwa.microservice.root.shared.dtos.PaginationResponseDTO;

public class PaginatedCommentResponseDto {
    private PaginationResponseDTO paginationResponseDTO;
    private List<CommentResponseDto> comments;

    public PaginatedCommentResponseDto() {
    }

    public PaginatedCommentResponseDto(PaginationResponseDTO paginationResponseDTO, List<CommentResponseDto> comments) {
        this.paginationResponseDTO = paginationResponseDTO;
        this.comments = comments;
    }

    public PaginationResponseDTO getPaginationResponseDTO() {
        return paginationResponseDTO;
    }

    public void setPaginationResponseDTO(PaginationResponseDTO paginationResponseDTO) {
        this.paginationResponseDTO = paginationResponseDTO;
    }

    public List<CommentResponseDto> getComments() {
        return comments;
    }

    public void setComments(List<CommentResponseDto> comments) {
        this.comments = comments;
    }

}
