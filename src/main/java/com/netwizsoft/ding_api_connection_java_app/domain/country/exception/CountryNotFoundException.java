package com.netwizsoft.ding_api_connection_java_app.domain.country.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
public class CountryNotFoundException extends RuntimeException {

    private HttpStatusCode httpStatusCode;

    private String statusCode;

    private String errorMessage;

    public CountryNotFoundException(HttpStatusCode httpStatusCode, String statusCode, String errorMessage) {
        super(errorMessage);
        this.httpStatusCode = httpStatusCode;
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
    }

    public CountryNotFoundException() {
        super();
    }

    public CountryNotFoundException(HttpStatusCode httpStatusCode, String errorMessage) {
        super(errorMessage);
        this.httpStatusCode = httpStatusCode;
        this.errorMessage = errorMessage;
    }
}
