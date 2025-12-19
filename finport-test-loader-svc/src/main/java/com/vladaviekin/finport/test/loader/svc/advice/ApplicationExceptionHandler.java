package com.vladaviekin.finport.test.loader.svc.advice;

import com.vladaviekin.finport.test.loader.svc.dto.error.Errors;
import com.vladaviekin.finport.test.loader.svc.service.local.MessageLocaleLanguage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@RestControllerAdvice
@RequiredArgsConstructor
public class ApplicationExceptionHandler {

    private final MessageLocaleLanguage messageLocaleLanguage;

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleInvalidArgument(MethodArgumentNotValidException ex) {
        Map<String, String> validation = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String massage = messageLocaleLanguage.massage(error.getDefaultMessage());
            validation.put(fieldName, massage);
        });

        return new ResponseEntity<>(validation, HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ErrorDTOException.class)
    public ResponseEntity<Errors> handleBusinessException(ErrorDTOException ex) {
        String massage = messageLocaleLanguage.massage(ex.getMessage());
        Errors errors = new Errors(HttpStatus.BAD_REQUEST, massage);
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

}
