package com.netwizsoft.ding_api_connection_java_app.controller.account.dto;

import com.netwizsoft.ding_api_connection_java_app.common.Languages;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserProfileDetailsRS {

    private String firstName;

    private String lastName;

    private Languages language;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;
}
