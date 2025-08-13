package api.tchiiwa.microservice.features.share.application.dtos;

import java.util.UUID;

import api.tchiiwa.microservice.features.share.domain.enums.TargetTypeEnum;
import io.smallrye.common.constraint.NotNull;

public class ShareCreateRequestDto {
    @NotNull
    private UUID userId;

    @NotNull
    private TargetTypeEnum targetType;

    @NotNull
    private UUID targetId;

    @NotNull
    private String sharedTo;

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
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

    public UUID getTargetId() {
        return targetId;
    }

    public void setTargetId(UUID targetId) {
        this.targetId = targetId;
    }

}
