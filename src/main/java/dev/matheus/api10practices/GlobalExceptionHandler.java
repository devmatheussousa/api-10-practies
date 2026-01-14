package dev.matheus.api10practices;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    //Tratamento de exceção para validação de argumentos de méto-do
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationError() {
        return ResponseEntity.badRequest().build();
    }

    public Exception handlePageError() {
        return new Exception("Page number must be 0");
    }
}
