package api.tchiiwa.microservice.features.view.domain.exceptions;

public class ViewNotFoundException extends RuntimeException {
    public ViewNotFoundException(String message) {
        super(message);
    }
}
