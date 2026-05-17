package fr.omnilog.omnibase_api.exceptions;

import fr.omnilog.omnibase_api.event.controller.EventController;
import fr.omnilog.omnibase_api.exceptions.custom_exception.BadRequestException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ControllerAdvice
public class ExceptionHandler {
    private static final Logger LOGGER = LogManager.getLogger(EventController.class);
    @org.springframework.web.bind.annotation.ExceptionHandler(NotFoundException.class)
    public ResponseEntity<CustomError> handleNotFoundException(NotFoundException ex) {
        ex.printStackTrace();
        LOGGER.error("Error during processing: ", ex);
        CustomError error = new CustomError();
        error.setCode(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(ExistingDataException.class)
    public ResponseEntity<CustomError> handleExistingDataException(ExistingDataException ex) {
        ex.printStackTrace();
        LOGGER.error("Error during processing: ", ex);
        CustomError error = new CustomError();
        error.setCode(HttpStatus.CONFLICT.value());
        error.setMessage(ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(BadRequestException.class)
    public ResponseEntity<CustomError> handleBadRequestException(BadRequestException ex) {
        ex.printStackTrace();
        LOGGER.error("Error during processing: ", ex);
        CustomError error = new CustomError();
        error.setCode(HttpStatus.BAD_REQUEST.value());
        error.setMessage(ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    public ResponseEntity<CustomError> handleGeneralException(Exception ex) {
        ex.printStackTrace();
        LOGGER.error("Error during processing: ", ex);
        CustomError error = new CustomError();
        error.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setMessage(ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
