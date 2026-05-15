package br.com.jonas.Spring_boot_essentials.hendler;

import br.com.jonas.Spring_boot_essentials.exception.ErrorResponse;
import br.com.jonas.Spring_boot_essentials.exception.NotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHendler {

    @ExceptionHandler(NotFound.class)
    public ResponseEntity<ErrorResponse> hendlerNotFoud(NotFound ex) {
        ErrorResponse response = ErrorResponse.builder()
                .massage(ex.getMessage())
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> hendleExeption(Exception ex) {
        ErrorResponse response = ErrorResponse.builder()
                .massage(ex.getMessage())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

    }
}
