package api.tchiiwa.microservice.imports.course.domain.exceptions;

public class CourseIdNotValidException extends RuntimeException {
    public CourseIdNotValidException(String message) {
        super(message);
    }
}
