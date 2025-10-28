package com.netwizsoft.ding_api_connection_java_app.application.security;

import com.netwizsoft.ding_api_connection_java_app.application.security.dto.AuthRQ;
import com.netwizsoft.ding_api_connection_java_app.application.security.dto.AuthenticationTokenRS;
import com.netwizsoft.ding_api_connection_java_app.controller.security.dto.UserRegisterDetailRQ;
import com.netwizsoft.ding_api_connection_java_app.controller.security.dto.UserRegisterDetailRS;

public interface UserCredentialService {

    UserRegisterDetailRS registerUser(UserRegisterDetailRQ userRegisterDetailRQ);

    AuthenticationTokenRS loginUser(AuthRQ authRQ);
}
