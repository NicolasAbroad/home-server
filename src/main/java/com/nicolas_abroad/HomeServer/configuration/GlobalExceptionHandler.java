package com.nicolas_abroad.HomeServer.configuration;

import com.nicolas_abroad.HomeServer.common.HomeException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HomeException.class)
    public Map<String, String> handleHomeException(HomeException e) {
        return Map.of("error", e.getMessage());
    }

}
