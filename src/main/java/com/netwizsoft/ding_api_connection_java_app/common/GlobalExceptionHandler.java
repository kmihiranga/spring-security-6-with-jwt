package com.netwizsoft.ding_api_connection_java_app.common;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserNotFoundException;
import com.netwizsoft.ding_api_connection_java_app.domain.common.exception.CurrencyNotFoundException;
import com.netwizsoft.ding_api_connection_java_app.domain.country.exception.CountryNotFoundException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashSet;
import java.util.Set;

@RestControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class GlobalExceptionHandler extends HttpResponseHandler {

    private final ObjectMapper objectMapper;

    @ExceptionHandler({AuthenticationException.class, JwtException.class })
    public ResponseEntity<MappingJacksonValue> handleUnauthorizedException(RuntimeException exception, WebRequest request) {

        log.info("Unauthorized access attempt: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(this.defaultResponseHandler(
                null,
                ApplicationStatus.UNAUTHORIZED.getCode(),
                exception.getMessage(),
                excludeFields,
                request.getDescription(false)
        ));
    }

    @ExceptionHandler({Exception.class, JsonProcessingException.class})
    public ResponseEntity<MappingJacksonValue> handleGenericException(Exception exception, WebRequest request) {

        log.info("An error occurred: {}", exception.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(this.defaultResponseHandler(
                null,
                ApplicationStatus.INTERNAL_SERVER_ERROR.getCode(),
                exception.getMessage(),
                null,
                request.getDescription(false))
        );
    }

    @ExceptionHandler({CountryNotFoundException.class})
    public ResponseEntity<MappingJacksonValue> handleCountryNotFoundException(Exception exception, WebRequest request) {

        log.info("Country not found exception: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(this.defaultResponseHandler(
                null,
                ApplicationStatus.NOT_FOUND.getCode(),
                exception.getMessage(),
                excludeFields,
                request.getDescription(false))
        );
    }

    @ExceptionHandler({CurrencyNotFoundException.class})
    public ResponseEntity<MappingJacksonValue> handleCurrencyNotFoundException(Exception exception, WebRequest request) {

        log.info("Currency not found exception: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(this.defaultResponseHandler(
                null,
                ApplicationStatus.NOT_FOUND.getCode(),
                exception.getMessage(),
                excludeFields,
                request.getDescription(false)
        ));
    }

    @ExceptionHandler({UserNotFoundException.class})
    public ResponseEntity<MappingJacksonValue> handleUserNotFoundException(Exception exception, WebRequest request) {

        log.info("User not found exception: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(this.defaultResponseHandler(
                null,
                ApplicationStatus.NOT_FOUND.getCode(),
                exception.getMessage(),
                excludeFields,
                request.getDescription(false))
        );
    }
}
