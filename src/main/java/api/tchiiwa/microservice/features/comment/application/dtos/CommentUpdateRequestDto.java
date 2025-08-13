package api.tchiiwa.microservice.features.comment.application.dtos;

import jakarta.validation.constraints.Size;

public class CommentUpdateRequestDto {
    @Size(min = 2, max = 100, message = "content must be between 2 and 50 characters")
    private String content;

    public String getContent() {
        return content;
    }
}
