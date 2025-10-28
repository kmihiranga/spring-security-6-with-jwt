package com.netwizsoft.ding_api_connection_java_app.common;

public interface RequestMappingConstants {

    String API_V1_BASE_PATH = "/api/V1";

    String AUTHENTICATION_PATH = API_V1_BASE_PATH + "/auth/signin";

    String USER_REGISTRATION_PATH = API_V1_BASE_PATH + "/auth/signup";

    String WELCOME_PATH = API_V1_BASE_PATH + "/welcome";

    String CREATE_USER_PROFILE_PATH = API_V1_BASE_PATH + "/user/profile/create";
}
