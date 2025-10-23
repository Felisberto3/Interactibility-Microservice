package api.tchiiwa.microservice.features.comment.application.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.ws.rs.QueryParam;

public class PaginationCommentRequestDto {
    @QueryParam("page")
    @Min(value = 0, message = "Page must be greater than or equal to 0")
    private int page;

    @QueryParam("size")
    @Min(value = 1, message = "Size must be at least 1")
    @Max(value = 100, message = "The maximum size allowed is 100")
    private int size;

    @QueryParam("repliesPage")
    @Min(value = 0, message = "Replies page must be greater than or equal to 0")
    private int repliesPage = 0; // default

    @QueryParam("repliesSize")
    @Min(value = 1, message = "Replies size must be at least 1")
    @Max(value = 50, message = "The maximum replies size allowed is 50")
    private int repliesSize = 3; // default

    // Getters
    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public int getRepliesPage() {
        return repliesPage;
    }

    public int getRepliesSize() {
        return repliesSize;
    }
}
