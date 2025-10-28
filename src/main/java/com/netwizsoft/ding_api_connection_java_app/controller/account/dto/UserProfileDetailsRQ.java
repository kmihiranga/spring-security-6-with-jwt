package com.netwizsoft.ding_api_connection_java_app.controller.account.dto;

import com.netwizsoft.ding_api_connection_java_app.common.Languages;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileDetailsRQ {

    private String firstName;

    private String lastName;

    private Languages language;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String company;

    private String phone;

    private String currencyId;

    private String countryId;

    private String userId;
}
