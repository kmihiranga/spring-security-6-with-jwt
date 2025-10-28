package com.netwizsoft.ding_api_connection_java_app.domain.account.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
public class UserProfileAlreadyExistsException extends RuntimeException {

    private HttpStatusCode httpStatusCode;

    private String statusCode;

    private String errorMessage;

    public UserProfileAlreadyExistsException(HttpStatusCode httpStatusCode, String statusCode, String errorMessage) {
        super(errorMessage);
        this.httpStatusCode = httpStatusCode;
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
    }

    public UserProfileAlreadyExistsException() {
        super();
    }

    public UserProfileAlreadyExistsException(HttpStatusCode httpStatusCode, String errorMessage) {
        super(errorMessage);
        this.httpStatusCode = httpStatusCode;
        this.errorMessage = errorMessage;
    }
}
