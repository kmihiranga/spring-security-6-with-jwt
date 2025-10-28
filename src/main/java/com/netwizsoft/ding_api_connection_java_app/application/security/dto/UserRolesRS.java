package com.netwizsoft.ding_api_connection_java_app.application.security.dto;

import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRoleType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRolesRS {

    private UserRoleType role;

    private String description;
}
