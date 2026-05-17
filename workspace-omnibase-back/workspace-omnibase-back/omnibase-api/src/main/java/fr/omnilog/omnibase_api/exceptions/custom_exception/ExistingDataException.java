package fr.omnilog.omnibase_api.exceptions.custom_exception;

public class ExistingDataException extends RuntimeException {
    public ExistingDataException(String message) {
        super(message);
    }
}
