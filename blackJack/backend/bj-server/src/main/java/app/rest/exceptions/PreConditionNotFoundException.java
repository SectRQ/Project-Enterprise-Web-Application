package app.rest.exceptions;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class PreConditionNotFoundException extends RuntimeException {
    public PreConditionNotFoundException(String message) {
        super(message);
    }
}
