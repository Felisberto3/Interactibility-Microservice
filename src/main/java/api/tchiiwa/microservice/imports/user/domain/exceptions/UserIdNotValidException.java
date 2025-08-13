package api.tchiiwa.microservice.imports.user.domain.exceptions;

public class UserIdNotValidException extends RuntimeException {
    public UserIdNotValidException(String message) {
        super(message);
    }
}
