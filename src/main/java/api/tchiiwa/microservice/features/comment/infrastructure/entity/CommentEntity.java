package api.tchiiwa.microservice.features.comment.infrastructure.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import api.tchiiwa.microservice.features.share.domain.enums.TargetTypeEnum;
import api.tchiiwa.microservice.imports.user.infrastructure.entity.UserEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "comments")
@SQLDelete(sql = "UPDATE comments SET deletedat = now() WHERE id = ?")
@SQLRestriction("deletedat IS NULL")
public class CommentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID uuid;

    @PrePersist
    private void generateValue() {
        this.uuid = UUID.randomUUID();
    }

    @Column(nullable = false, updatable = true)
    private String content;

    @ManyToOne
    @JoinColumn(name = "userId")
    private UserEntity user;

    @Column(nullable = false)
    private UUID targetId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TargetTypeEnum targetTypeEnum;

    @ManyToOne
    @JoinColumn(name = "parentCommentId")
    private CommentEntity parentComment; // nome igual

    private Long totalReplies;

    @OneToMany(mappedBy = "parentComment", cascade = CascadeType.ALL)
    private List<CommentEntity> replies = new ArrayList<>();

    @Column(updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(updatable = true, nullable = false)
    private LocalDateTime updateAt;

    private LocalDateTime deletedAt;

    public CommentEntity() {
    }

    public CommentEntity(Long id, UUID uuid, String content, UserEntity user, UUID targetId,
            TargetTypeEnum targetTypeEnum, CommentEntity parentComment, Long totalReplies, List<CommentEntity> replies,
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

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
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

    public CommentEntity getParentComment() {
        return parentComment;
    }

    public void setParentComment(CommentEntity parentComment) {
        this.parentComment = parentComment;
    }

    public Long getTotalReplies() {
        return totalReplies;
    }

    public void setTotalReplies(Long totalReplies) {
        this.totalReplies = totalReplies;
    }

    public List<CommentEntity> getReplies() {
        return replies;
    }

    public void setReplies(List<CommentEntity> replies) {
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
