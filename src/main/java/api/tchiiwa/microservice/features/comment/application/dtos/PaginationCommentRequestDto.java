package api.tchiiwa.microservice.features.comment.application.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.ws.rs.QueryParam;

public class PaginationCommentRequestDto {
    @QueryParam("page")
    @Min(value = 0, message = "Page must be greater than or equal to  0")
    private int page;

    @QueryParam("size")
    @Min(value = 1, message = "Size must be at least 1")
    @Max(value = 100, message = "The maximum size allowed is 100")
    private int size;

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

}
