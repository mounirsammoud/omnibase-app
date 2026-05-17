package fr.omnilog.omnibase_api.exceptions.custom_exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
