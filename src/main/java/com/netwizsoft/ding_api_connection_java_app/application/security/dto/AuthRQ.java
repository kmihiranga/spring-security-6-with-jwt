package com.netwizsoft.ding_api_connection_java_app.application.security.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRQ {

    private String email;

    private String password;
}
