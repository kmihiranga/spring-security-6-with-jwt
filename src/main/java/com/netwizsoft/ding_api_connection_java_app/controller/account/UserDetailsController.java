package com.netwizsoft.ding_api_connection_java_app.controller.account;

import com.netwizsoft.ding_api_connection_java_app.application.account.UserProfileDetailsApplicationService;
import com.netwizsoft.ding_api_connection_java_app.common.*;
import com.netwizsoft.ding_api_connection_java_app.controller.account.dto.UserProfileDetailsRQ;
import com.netwizsoft.ding_api_connection_java_app.controller.account.dto.UserProfileDetailsRS;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserProfileAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.util.HashSet;
import java.util.Set;

@RestController
@Slf4j
@RequiredArgsConstructor
public class UserDetailsController extends HttpResponseHandler {

    private final UserProfileDetailsApplicationService userProfileDetailsApplicationService;

    // create user profile details
    @RequestMapping(RequestMappingConstants.CREATE_USER_PROFILE_PATH)
    @ResponseStatus(HttpStatus.CREATED)
    private ResponseEntity<MappingJacksonValue> createProfile(@RequestBody UserProfileDetailsRQ userProfileDetailsRQ) {

        log.info("Creating user profile with");

        UserProfileDetailsRS userProfileDetailsRS = userProfileDetailsApplicationService.createUserProfileDetails(userProfileDetailsRQ);

        return ResponseEntity.status(HttpStatus.CREATED).body(this.defaultResponseHandler(
                userProfileDetailsRS,
                ApplicationStatus.SUCCESS.getCode(),
                "User profile created successfully.",
                null,
                RequestMappingConstants.CREATE_USER_PROFILE_PATH
        ));
    }

    @ExceptionHandler({UserProfileAlreadyExistsException.class})
    public ResponseEntity<MappingJacksonValue> handleUserProfileAlreadyExists(Exception exception, WebRequest request) {

        log.info("User profile already exists: {}", exception.getMessage());

        // list of fields to exclude
        Set<String> excludeFields = new HashSet<>();
        excludeFields.add(CommonConstants.DATA);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(this.defaultResponseHandler(
                null,
                ApplicationStatus.INTERNAL_SERVER_ERROR.getCode(),
                exception.getMessage(),
                excludeFields,
                request.getDescription(false).replace(CommonConstants.URI_PATH_IGNORE_PATTERN, "")
        ));
    }
}
