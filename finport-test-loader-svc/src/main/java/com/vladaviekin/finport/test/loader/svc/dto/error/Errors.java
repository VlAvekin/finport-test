package com.vladaviekin.finport.test.loader.svc.dto.error;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Data
@RequiredArgsConstructor
public class Errors {

    private final HttpStatus status;
    private final String error;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp = LocalDateTime.now();

}
