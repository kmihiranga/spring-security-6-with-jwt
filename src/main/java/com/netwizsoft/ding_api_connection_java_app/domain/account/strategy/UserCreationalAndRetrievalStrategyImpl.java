package com.netwizsoft.ding_api_connection_java_app.domain.account.strategy;

import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import com.netwizsoft.ding_api_connection_java_app.domain.account.User;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserProfile;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserNotFoundException;
import com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.account.UserProfileRepository;
import com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.account.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserCreationalAndRetrievalStrategyImpl implements UserCreationalAndRetrievalStrategy {

    private final UserRepository userRepository;

    private final UserProfileRepository userProfileRepository;

    @Override
    public User retrieveUserByEmail(String email) {

        log.info("Retrieving user details by email: {}", email);

        Optional<User> users = userRepository.findByEmailAndDeleted(email, false);

        if (users.isEmpty()) {
            log.info("User not found with email {}", email);

            throw new UserNotFoundException(HttpStatus.NOT_FOUND, CommonConstants.HTTP_STATUS_USER_NOT_FOUND);
        }

        log.info("Retrieved user details by email.");

        return users.get();
    }

    @Override
    public User retrieveUserById(String userId) {

        log.info("Retrieving user details by ID: {}", userId);

        Optional<User> users = userRepository.findByIdAndDeleted(userId, false);

        if (users.isEmpty()) {
            log.info("User not found with ID {}", userId);

            throw new UserNotFoundException(HttpStatus.NOT_FOUND, CommonConstants.HTTP_STATUS_USER_NOT_FOUND);
        }

        log.info("Retrieved user details by ID.");

        return users.get();
    }

    @Override
    public User createUser(User user) {

        log.info("Creating new user with email: {}", user.getEmail());

        User createdUser = userRepository.save(user);

        log.info("User created successfully with email: {}", user.getEmail());

        return createdUser;
    }

    @Override
    public boolean checkIfUserExists(String email) {

        log.info("Checking user details by email: {}", email);

        Optional<User> users = userRepository.findByEmailAndDeleted(email, false);

        if (users.isEmpty()) {
            log.info("No existing user with email {}", email);

           return true;
        }

        log.info("Existing user found with email {}", email);

        return false;
    }

    @Override
    public UserProfile createUserProfileDetails(UserProfile userProfile) {

        log.info("Creating user profile details.");

        UserProfile savedProfile = userProfileRepository.save(userProfile);

        log.info("User profile details created successfully.");

        return savedProfile;
    }

    @Override
    public boolean checkIfUserProfileExistsByUserId(String userId) {

        log.info("Checking user profile details by user ID: {}", userId);

        Optional<UserProfile> userProfiles = userProfileRepository.findByUserIdAndDeleted(userId, false);

        if (userProfiles.isEmpty()) {

            log.info("No existing user profile with user ID {}", userId);

            return false;
        }

        log.info("Existing user profile found with user ID {}", userId);

        return true;
    }
}
