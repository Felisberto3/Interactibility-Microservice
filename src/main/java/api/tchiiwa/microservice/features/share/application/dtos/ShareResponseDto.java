package api.tchiiwa.microservice.features.share.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import api.tchiiwa.microservice.features.share.domain.enums.TargetTypeEnum;
import api.tchiiwa.microservice.imports.user.domain.models.UserModel;

public class ShareResponseDto {
    private Long id;
    private UUID uuid;

    private UserModel user;

    private TargetTypeEnum targetType;

    private String sharedTo;

    private LocalDateTime createdAt;

    private LocalDateTime updateAt;

    public ShareResponseDto() {
    }

    public ShareResponseDto(Long id, UUID uuid, UserModel user, TargetTypeEnum targetType, String sharedTo,
            LocalDateTime createdAt, LocalDateTime updateAt) {
        this.id = id;
        this.uuid = uuid;
        this.user = user;
        this.targetType = targetType;
        this.sharedTo = sharedTo;
        this.createdAt = createdAt;
        this.updateAt = updateAt;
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

    public UserModel getUser() {
        return user;
    }

    public void setUser(UserModel user) {
        this.user = user;
    }

    public TargetTypeEnum getTargetType() {
        return targetType;
    }

    public void setTargetType(TargetTypeEnum targetType) {
        this.targetType = targetType;
    }

    public String getSharedTo() {
        return sharedTo;
    }

    public void setSharedTo(String sharedTo) {
        this.sharedTo = sharedTo;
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

}
