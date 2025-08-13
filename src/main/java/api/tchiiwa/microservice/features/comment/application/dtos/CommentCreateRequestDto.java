package api.tchiiwa.microservice.features.comment.application.dtos;

import java.util.UUID;

import api.tchiiwa.microservice.features.share.domain.enums.TargetTypeEnum;
import jakarta.validation.constraints.NotNull;

public class CommentCreateRequestDto {

    @NotNull(message = "field content cannot be null")
    private String content;

    @NotNull(message = "field userId cannot be null")
    private UUID userId;

    @NotNull(message = "field targetId cannot be null")
    private UUID targetId;

    @NotNull(message = "field targetType cannot be null")
    private TargetTypeEnum targetType;

    private UUID parentCommentId;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getTargetId() {
        return targetId;
    }

    public void setTargetId(UUID targetId) {
        this.targetId = targetId;
    }

    public TargetTypeEnum getTargetType() {
        return targetType;
    }

    public void setTargetType(TargetTypeEnum targetType) {
        this.targetType = targetType;
    }

    public UUID getParentCommentId() {
        return parentCommentId;
    }

    public void setParentCommentId(UUID parentCommentId) {
        this.parentCommentId = parentCommentId;
    }

}
