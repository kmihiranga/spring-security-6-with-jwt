package com.netwizsoft.ding_api_connection_java_app.application.security;

import com.netwizsoft.ding_api_connection_java_app.application.security.dto.*;
import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import com.netwizsoft.ding_api_connection_java_app.controller.security.dto.UserRegisterDetailRQ;
import com.netwizsoft.ding_api_connection_java_app.controller.security.dto.UserRegisterDetailRS;
import com.netwizsoft.ding_api_connection_java_app.domain.account.User;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRole;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserRoleType;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserAlreadyExistsException;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserRegistrationException;
import com.netwizsoft.ding_api_connection_java_app.domain.account.strategy.UserCreationalAndRetrievalStrategy;
import com.netwizsoft.ding_api_connection_java_app.domain.account.strategy.UserRoleCreationalAndRetrievalStrategy;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserCredentialServiceImpl implements UserCredentialService {

    private final AuthenticationManager authenticationProvider;

    private final UserCreationalAndRetrievalStrategy userCreationalAndRetrievalStrategy;

    private final UserRoleCreationalAndRetrievalStrategy userRoleCreationalAndRetrievalStrategy;

    private final JwtTokenApplicationService jwtTokenApplicationService;

    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserRegisterDetailRS registerUser(UserRegisterDetailRQ userRegisterDetailRQ) {

        log.info("Starting user registration process for email: {}", userRegisterDetailRQ.getEmail());

        // check if user already exists
        boolean existingUser = userCreationalAndRetrievalStrategy.checkIfUserExists(userRegisterDetailRQ.getEmail());

        if (!existingUser) {
            log.info("User already exists with email: {}", userRegisterDetailRQ.getEmail());

            throw new UserAlreadyExistsException(HttpStatus.BAD_REQUEST, CommonConstants.HTTP_STATUS_USER_ALREADY_EXISTS);
        }

        User user = constructUserFromUserRegisterDetailRQ(userRegisterDetailRQ);

        // assign default role to user
        UserRole userRole = userRoleCreationalAndRetrievalStrategy.retrieveUserRoleByName(UserRoleType.ROLE_USER);
        user.addRole(userRole);

        // save user details
        User createdUser = userCreationalAndRetrievalStrategy.createUser(user);

        if (createdUser == null) {
            log.info("User registration failed for email: {}", userRegisterDetailRQ.getEmail());

            throw new UserRegistrationException(HttpStatus.BAD_REQUEST, CommonConstants.HTTP_STATUS_USER_REGISTRATION_FAILED);
        }

        log.info("Created user details. {}", createdUser);

        log.info("User registered successfully with email: {}", userRegisterDetailRQ.getEmail());

        return constructUserRegisterDetailRS(createdUser);
    }

    @Override
    public AuthenticationTokenRS loginUser(AuthRQ authRQ) {

        log.info("Starting user login process for email: {}", authRQ.getEmail());

        final Authentication authentication = authenticationProvider.authenticate(
          new UsernamePasswordAuthenticationToken(
                    authRQ.getEmail(),
                    authRQ.getPassword()
          )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String token = jwtTokenApplicationService.generateToken(userDetails.getUsername());

        Date expirationDate = jwtTokenApplicationService.extractExpiration(token);

        log.info("User login successful for email: {}", authRQ.getEmail());

        return constructAuthenticationTokenRS(token, expirationDate);
    }

    private User constructUserFromUserRegisterDetailRQ(UserRegisterDetailRQ userRegisterDetailRQ) {
        return User.builder()
                .email(userRegisterDetailRQ.getEmail())
                .password(passwordEncoder.encode(userRegisterDetailRQ.getPassword()))
                .roles(new HashSet<>())
                .build();
    }

    private UserRegisterDetailRS constructUserRegisterDetailRS(User user) {
        return UserRegisterDetailRS.builder()
                .email(user.getEmail())
                .role(constructUserRolesRS(user.getRoles()))
                .createdDate(user.getCreatedDate())
                .build();
    }

    private AuthenticationTokenRS constructAuthenticationTokenRS(String token, Date expirationDate) {
        return AuthenticationTokenRS.builder()
                .accessToken(token)
                .expiresIn(expirationDate)
                .tokenType(CommonConstants.BEARER_.replace(" ", ""))
                .build();
    }

    private Set<UserRolesRS> constructUserRolesRS(Set<UserRole> userRoles) {
        Set<UserRolesRS> userRolesRS = new HashSet<>();
        for (UserRole role: userRoles) {
            UserRolesRS userRole = new UserRolesRS();
            userRole.setRole(role.getRole());
            userRole.setDescription(role.getDescription());
            userRolesRS.add(userRole);
        }
        return userRolesRS;
    }
}
