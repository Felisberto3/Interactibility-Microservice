package api.tchiiwa.microservice.features.share.domain.exceptions;

public class ShareNotFoundException extends RuntimeException {
    public ShareNotFoundException(String message) {
        super(message);
    }
}
