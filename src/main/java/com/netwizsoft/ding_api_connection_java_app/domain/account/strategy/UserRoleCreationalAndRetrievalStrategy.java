package com.netwizsoft.ding_api_connection_java_app.domain.account.strategy;

import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRoleType;

import java.util.Optional;

public interface UserRoleCreationalAndRetrievalStrategy {

    UserRole retrieveUserRoleByName(UserRoleType roleName);
}
