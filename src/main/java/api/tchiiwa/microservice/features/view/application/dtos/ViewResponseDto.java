package api.tchiiwa.microservice.features.view.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import api.tchiiwa.microservice.features.view.domain.enums.TargetTypeEnum;
import api.tchiiwa.microservice.imports.user.application.dtos.UserResponseDto;

public class ViewResponseDto {
    private Long id;
    private UUID uuid;
    private UserResponseDto user;
    private UUID targetId;
    private TargetTypeEnum targetType;

    private LocalDateTime viewedAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;

    public ViewResponseDto() {

    }

    public ViewResponseDto(Long id, UUID uuid, UserResponseDto user, UUID targetId, TargetTypeEnum targetType,
            LocalDateTime viewedAt, LocalDateTime updatedAt, LocalDateTime deletedAt) {
        this.id = id;
        this.uuid = uuid;
        this.user = user;
        this.targetId = targetId;
        this.targetType = targetType;
        this.viewedAt = viewedAt;
        this.updatedAt = updatedAt;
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

    public TargetTypeEnum getTargetType() {
        return targetType;
    }

    public void setTargetType(TargetTypeEnum targetType) {
        this.targetType = targetType;
    }

    public LocalDateTime getViewedAt() {
        return viewedAt;
    }

    public void setViewedAt(LocalDateTime viewedAt) {
        this.viewedAt = viewedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

}
