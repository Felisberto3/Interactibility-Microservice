package api.tchiiwa.microservice.features.comment.domain.exceptions;

public class CommentNotValidException extends RuntimeException {
    public CommentNotValidException(String message) {
        super(message);
    }
}
