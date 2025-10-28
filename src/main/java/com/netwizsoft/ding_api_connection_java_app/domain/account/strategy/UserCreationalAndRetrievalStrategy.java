package com.netwizsoft.ding_api_connection_java_app.domain.account.strategy;

import com.netwizsoft.ding_api_connection_java_app.domain.account.User;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserProfile;

public interface UserCreationalAndRetrievalStrategy {

    User retrieveUserByEmail(String email);

    User retrieveUserById(String userId);

    User createUser(User user);

    boolean checkIfUserExists(String email);

    UserProfile createUserProfileDetails(UserProfile userProfile);

    boolean checkIfUserProfileExistsByUserId(String userId);
}
