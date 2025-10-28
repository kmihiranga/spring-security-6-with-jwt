package com.netwizsoft.ding_api_connection_java_app.application.security.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Builder
public class AuthenticationTokenRS {

    private String accessToken;

    private Date expiresIn;

    private String tokenType;
}
