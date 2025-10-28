package com.netwizsoft.ding_api_connection_java_app.domain.account.strategy;

import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRoleType;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserRoleNotFoundException;
import com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.account.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserRoleCreationalAndRetrievalStrategyImpl implements UserRoleCreationalAndRetrievalStrategy {

    private final UserRoleRepository userRoleRepository;

    @Override
    public UserRole retrieveUserRoleByName(UserRoleType roleName) {

        log.info("Retrieving user role by name: {}", roleName);

        UserRole userRole = userRoleRepository.findByRoleAndDeleted(roleName, false);

        if (userRole == null) {
            log.info("User role not found.");

            throw new UserRoleNotFoundException(HttpStatus.NOT_FOUND,
                    CommonConstants.HTTP_STATUS_USER_ROLE_NOT_FOUND);
        }

        log.info("Retrieved user role by name.");

        return userRole;
    }
}
