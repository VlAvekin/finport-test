package com.vladaviekin.finport.test.loader.svc.service.local;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

/**
 * @author Vlad Aviekin
 * date 18.12.2025
 */

@Slf4j
@Service
@AllArgsConstructor
public class MessageLocaleLanguage {

    private final MessageSource messageSource;

    public String massage(String message) {
        return massage(Locale.getDefault(), message);
    }

    public String massage(Locale locale, String message, Object... args) {
        try {
            return messageSource.getMessage(message, args, locale);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return message;
    }

}
