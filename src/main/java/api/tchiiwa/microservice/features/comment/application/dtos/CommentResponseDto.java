package api.tchiiwa.microservice.features.comment.application.dtos;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.features.share.domain.enums.TargetTypeEnum;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;

public class CommentResponseDto {
    private Long id;
    private UUID uuid;
    private String content;
    private UserResponseDto user;
    private UUID targetId;
    private TargetTypeEnum targetTypeEnum;
    private CommentResponseDto parentComment;
    private List<CommentResponseDto> answers;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private LocalDateTime deletedAt;

    public CommentResponseDto() {
    }

    public CommentResponseDto(Long id, UUID uuid, String content, UserResponseDto user, UUID targetId,
            TargetTypeEnum targetTypeEnum, CommentResponseDto parentComment, List<CommentResponseDto> answers,
            LocalDateTime createdAt, LocalDateTime updateAt, LocalDateTime deletedAt) {
        this.id = id;
        this.uuid = uuid;
        this.content = content;
        this.user = user;
        this.targetId = targetId;
        this.targetTypeEnum = targetTypeEnum;
        this.parentComment = parentComment;
        this.answers = answers;
        this.createdAt = createdAt;
        this.updateAt = updateAt;
        this.deletedAt = deletedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public UserResponseDto getUser() {
        return user;
    }

    public void setUser(UserResponseDto user) {
        this.user = user;
    }

    public UUID getTargetId() {
        return targetId;
    }

    public void setTargetId(UUID targetId) {
        this.targetId = targetId;
    }

    public TargetTypeEnum getTargetTypeEnum() {
        return targetTypeEnum;
    }

    public void setTargetTypeEnum(TargetTypeEnum targetTypeEnum) {
        this.targetTypeEnum = targetTypeEnum;
    }

    public CommentResponseDto getParentComment() {
        return parentComment;
    }

    public void setParentComment(CommentResponseDto parentComment) {
        this.parentComment = parentComment;
    }

    public List<CommentResponseDto> getAnswers() {
        return answers;
    }

    public void setAnswers(List<CommentResponseDto> answers) {
        this.answers = answers;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

}
