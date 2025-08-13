package api.tchiiwa.microservice.features.share.domain.exceptions;

public class ShareIdNotValidException extends RuntimeException {
    public ShareIdNotValidException(String message) {
        super(message);
    }
}
