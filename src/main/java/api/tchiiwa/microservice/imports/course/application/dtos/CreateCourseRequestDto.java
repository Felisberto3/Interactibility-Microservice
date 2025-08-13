package api.tchiiwa.microservice.imports.course.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public class CreateCourseRequestDto {
    @NotNull(message = "field id cannot be null")
    private Long id;

    @NotNull(message = "field uuid cannot be null")
    private UUID uuid;

    @NotNull(message = "field title cannot be null")
    private String title;

    @NotNull(message = "field totalComments cannot be null")
    private Long totalComments;

    @NotNull(message = "field totalShares cannot be null")
    private Long totalShares;

    @NotNull(message = "field totalViews cannot be null")
    private Long totalViews;

    @NotNull(message = "field createdAt cannot be null")
    private LocalDateTime createdAt;

    @NotNull(message = "field updatedAt cannot be null")
    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    public CreateCourseRequestDto() {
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
