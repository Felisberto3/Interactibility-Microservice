package api.tchiiwa.microservice.features.comment.domain.models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import api.tchiiwa.microservice.features.share.domain.enums.TargetTypeEnum;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;

public class CommentModel {
    private Long id;
    private UUID uuid;
    private String content;
    private UserModel user;
    private UUID targetId;
    private TargetTypeEnum targetTypeEnum;
    private CommentModel parentComment; // nome igual
    private Long totalReplies;
    private List<CommentModel> replies;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private LocalDateTime deletedAt;

    public CommentModel() {
    }

    public CommentModel(Long id, UUID uuid, String content, UserModel user, UUID targetId,
            TargetTypeEnum targetTypeEnum, CommentModel parentComment, Long totalReplies, List<CommentModel> replies,
            LocalDateTime createdAt, LocalDateTime updateAt, LocalDateTime deletedAt) {
        this.id = id;
        this.uuid = uuid;
        this.content = content;
        this.user = user;
        this.targetId = targetId;
        this.targetTypeEnum = targetTypeEnum;
        this.parentComment = parentComment;
        this.totalReplies = totalReplies;
        this.replies = replies;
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

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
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

    public CommentModel getParentComment() {
        return parentComment;
    }

    public void setParentComment(CommentModel parentComment) {
        this.parentComment = parentComment;
    }

    public Long getTotalReplies() {
        return totalReplies;
    }

    public void setTotalReplies(Long totalReplies) {
        this.totalReplies = totalReplies;
    }

    public List<CommentModel> getReplies() {
        return replies;
    }

    public void setReplies(List<CommentModel> replies) {
        this.replies = replies;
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
