package com.netwizsoft.ding_api_connection_java_app.controller.security.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.netwizsoft.ding_api_connection_java_app.application.security.dto.UserRolesRS;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.Set;

@Getter
@Setter
@Builder
public class UserRegisterDetailRS {

    private String email;

    private Set<UserRolesRS> role;

    @JsonProperty("created_date")
    private Date createdDate;
}
