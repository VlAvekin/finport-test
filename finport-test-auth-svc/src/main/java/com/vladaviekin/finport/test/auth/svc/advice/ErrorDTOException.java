package com.vladaviekin.finport.test.auth.svc.advice;


/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

public class ErrorDTOException extends Exception {
    public ErrorDTOException(String message) {
        super(message);
    }
}
