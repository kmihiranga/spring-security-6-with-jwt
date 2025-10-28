package com.netwizsoft.ding_api_connection_java_app.common;

import com.fasterxml.jackson.annotation.JsonFilter;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@JsonFilter(CommonConstants.API_RESPONSE_FILTER)
public class ApiResponse<T> {

    private int status;

    private String message;

    private T data;

    private LocalDateTime timestamp;

    private String path;

    public ApiResponse(int status, String message, T data, String path) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
        this.path = path;
    }
}
