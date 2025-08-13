package api.tchiiwa.microservice.features.view.application.dtos;

import java.util.UUID;

import api.tchiiwa.microservice.features.view.domain.enums.TargetTypeEnum;
import jakarta.validation.constraints.NotNull;

public class ViewCreateRequestDto {

    @NotNull(message = "UserId cannot be null")
    private UUID userId;
    @NotNull(message = "targetId cannot be null")
    private UUID targetId;

    @NotNull(message = "targetType cannot be null")
    private TargetTypeEnum targetType;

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

}
