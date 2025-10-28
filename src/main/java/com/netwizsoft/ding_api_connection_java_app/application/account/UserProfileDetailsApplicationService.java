package com.netwizsoft.ding_api_connection_java_app.application.account;

import com.netwizsoft.ding_api_connection_java_app.controller.account.dto.UserProfileDetailsRQ;
import com.netwizsoft.ding_api_connection_java_app.controller.account.dto.UserProfileDetailsRS;

public interface UserProfileDetailsApplicationService {

    UserProfileDetailsRS createUserProfileDetails(UserProfileDetailsRQ userProfileDetailsRQ);
}
