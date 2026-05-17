package fr.omnilog.omnibase_api.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

@Data
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomError {
    private int code;
    private Date timestamp;
    private String message;
    private String description;
}
