package com.netwizsoft.ding_api_connection_java_app.common;

import lombok.Getter;

@Getter
public enum ApplicationStatus {

    SUCCESS(0, "Operation completed successfully."),
    ERROR(1, "An error occurred during the operation."),
    NOT_FOUND(2, "The requested resource was not found."),
    UNAUTHORIZED(3, "Unauthorized access."),
    INTERNAL_SERVER_ERROR(4, "Internal server error."),
    FORBIDDEN(5, "Forbidden access.");

    private final int code;

    private final String message;

    ApplicationStatus(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
