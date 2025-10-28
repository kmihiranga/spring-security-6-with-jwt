package com.netwizsoft.ding_api_connection_java_app.domain.common.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
public class CurrencyNotFoundException extends RuntimeException {

    private HttpStatusCode httpStatusCode;

    private String statusCode;

    private String errorMessage;

    public CurrencyNotFoundException(HttpStatusCode httpStatusCode, String statusCode, String errorMessage) {
        super(errorMessage);
        this.httpStatusCode = httpStatusCode;
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
    }

    public CurrencyNotFoundException() {
        super();
    }

    public CurrencyNotFoundException(HttpStatusCode httpStatusCode, String errorMessage) {
        super(errorMessage);
        this.httpStatusCode = httpStatusCode;
        this.errorMessage = errorMessage;
    }
}
