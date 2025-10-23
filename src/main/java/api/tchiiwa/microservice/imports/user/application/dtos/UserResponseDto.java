package api.tchiiwa.microservice.imports.user.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserResponseDto {
    private UUID refUuid;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserResponseDto() {
    }

    public UserResponseDto(UUID refUuid, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.refUuid = refUuid;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getRefUuid() {
        return refUuid;
    }

    public void setRefUuid(UUID refUuid) {
        this.refUuid = refUuid;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

}
