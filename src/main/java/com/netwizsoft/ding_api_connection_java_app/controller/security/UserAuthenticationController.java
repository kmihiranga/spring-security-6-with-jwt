package com.netwizsoft.ding_api_connection_java_app.controller.security;

import com.netwizsoft.ding_api_connection_java_app.application.security.UserCredentialService;
import com.netwizsoft.ding_api_connection_java_app.application.security.dto.AuthRQ;
import com.netwizsoft.ding_api_connection_java_app.application.security.dto.AuthenticationTokenRS;
import com.netwizsoft.ding_api_connection_java_app.common.*;
import com.netwizsoft.ding_api_connection_java_app.controller.security.dto.UserRegisterDetailRQ;
import com.netwizsoft.ding_api_connection_java_app.controller.security.dto.UserRegisterDetailRS;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserAlreadyExistsException;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserRegistrationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UserAuthenticationController extends HttpResponseHandler {

    private final UserCredentialService userCredentialService;

    @PostMapping(RequestMappingConstants.AUTHENTICATION_PATH)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<MappingJacksonValue> authenticateUser(@RequestBody AuthRQ authRQ) {

        log.info("Starting user authentication for email {}", authRQ.getEmail());

        AuthenticationTokenRS authenticationTokenRS = userCredentialService.loginUser(authRQ);

        log.info("User authentication successful for email {}", authRQ.getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(this.defaultResponseHandler(
                authenticationTokenRS,
                ApplicationStatus.SUCCESS.getCode(),
                "Successfully Authenticated.",
                null,
                RequestMappingConstants.AUTHENTICATION_PATH
        ));
    }

    @PostMapping(RequestMappingConstants.USER_REGISTRATION_PATH)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<MappingJacksonValue> registerUser(@RequestBody UserRegisterDetailRQ userRegisterDetailRQ) {

        log.info("Starting user registration for email {}", userRegisterDetailRQ.getEmail());

        UserRegisterDetailRS userRegisterDetailRS = userCredentialService.registerUser(userRegisterDetailRQ);

        log.info("User registration successful for email {}", userRegisterDetailRQ.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED).body(this.defaultResponseHandler(
                userRegisterDetailRS,
                ApplicationStatus.SUCCESS.getCode(),
                "User registered successfully.",
                null,
                RequestMappingConstants.USER_REGISTRATION_PATH
        ));
    }

    @GetMapping(RequestMappingConstants.WELCOME_PATH)
    @ResponseStatus(HttpStatus.OK)
    public String welcome() {
        return "Welcome to Ding API Connection Java Application!";
    }

    @ExceptionHandler({UserAlreadyExistsException.class})
    public ResponseEntity<MappingJacksonValue> handleUserAlreadyExistsException(Exception exception) {

        log.info("User already existing exception: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(this.defaultResponseHandler(
                null,
                HttpStatus.BAD_REQUEST.value(),
                exception.getMessage(),
                excludeFields,
                RequestMappingConstants.USER_REGISTRATION_PATH
        ));
    }

    @ExceptionHandler({UserRegistrationException.class})
    public ResponseEntity<MappingJacksonValue> handleUserRegistrationException(Exception exception) {

        log.info("User registration failed: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(this.defaultResponseHandler(
                null,
                HttpStatus.BAD_REQUEST.value(),
                exception.getMessage(),
                excludeFields,
                RequestMappingConstants.USER_REGISTRATION_PATH
        ));
    }
}
