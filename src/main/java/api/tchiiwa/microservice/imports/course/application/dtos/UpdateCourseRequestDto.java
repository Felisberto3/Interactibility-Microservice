package api.tchiiwa.microservice.imports.course.application.dtos;

import java.time.LocalDateTime;

public class UpdateCourseRequestDto {
    private String title;

    private Long totalComments;

    private Long totalShares;

    private Long totalViews;

    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;

    public String getTitle() {
        return title;
    }

    public Long getTotalComments() {
        return totalComments;
    }

    public Long getTotalShares() {
        return totalShares;
    }

    public Long getTotalViews() {
        return totalViews;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

}
