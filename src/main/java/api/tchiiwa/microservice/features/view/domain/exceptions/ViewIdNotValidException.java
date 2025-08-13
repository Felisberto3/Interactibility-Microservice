package api.tchiiwa.microservice.features.view.domain.exceptions;

public class ViewIdNotValidException extends RuntimeException {
    public ViewIdNotValidException(String message) {
        super(message);
    }
}
