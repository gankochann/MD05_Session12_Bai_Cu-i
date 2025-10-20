package ra.name.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.name.exception.HttpConfictException;

import java.lang.module.FindException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNoSuch(NoSuchElementException ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(MethodArgumentNotValidException ex){
        List<FieldError> fieldErrors = ex.getFieldErrors();
        Map<String,String> error = new HashMap<>();
        fieldErrors.forEach(er->{
            error.put(er.getField(),er.getDefaultMessage());
        });
        return new ResponseEntity<>(error.toString(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpConfictException.class)
    public ResponseEntity<String> handleHttpConflict(HttpConfictException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.CONFLICT);
    }
}
