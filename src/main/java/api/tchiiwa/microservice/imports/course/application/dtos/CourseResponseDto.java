package api.tchiiwa.microservice.imports.course.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public class CourseResponseDto {
    private Long id;
    private UUID refUuid;

    private String title;

    private Long totalComments = 0L;

    private Long totalShares = 0L;

    private Long totalViews = 0L;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    public CourseResponseDto() {
    }

    public CourseResponseDto(Long id, UUID refUuid, String title, Long totalComments, Long totalShares, Long totalViews,
            LocalDateTime createdAt, LocalDateTime updatedAt, LocalDateTime deletedAt) {
        this.id = id;
        this.refUuid = refUuid;
        this.title = title;
        this.totalComments = totalComments;
        this.totalShares = totalShares;
        this.totalViews = totalViews;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getRefUuid() {
        return refUuid;
    }

    public void setRefUuid(UUID refUuid) {
        this.refUuid = refUuid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getTotalComments() {
        return totalComments;
    }

    public void setTotalComments(Long totalComments) {
        this.totalComments = totalComments;
    }

    public Long getTotalShares() {
        return totalShares;
    }

    public void setTotalShares(Long totalShares) {
        this.totalShares = totalShares;
    }

    public Long getTotalViews() {
        return totalViews;
    }

    public void setTotalViews(Long totalViews) {
        this.totalViews = totalViews;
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

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

}
