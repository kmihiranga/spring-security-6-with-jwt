package com.netwizsoft.ding_api_connection_java_app.application.account;

import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import com.netwizsoft.ding_api_connection_java_app.controller.account.dto.UserProfileDetailsRQ;
import com.netwizsoft.ding_api_connection_java_app.controller.account.dto.UserProfileDetailsRS;
import com.netwizsoft.ding_api_connection_java_app.domain.account.User;
import com.netwizsoft.ding_api_connection_java_app.domain.account.UserProfile;
import com.netwizsoft.ding_api_connection_java_app.domain.account.exception.UserProfileAlreadyExistsException;
import com.netwizsoft.ding_api_connection_java_app.domain.account.strategy.UserCreationalAndRetrievalStrategy;
import com.netwizsoft.ding_api_connection_java_app.domain.common.Currency;
import com.netwizsoft.ding_api_connection_java_app.domain.common.strategy.CurrencyCreationalAndRetrievalStrategy;
import com.netwizsoft.ding_api_connection_java_app.domain.country.Country;
import com.netwizsoft.ding_api_connection_java_app.domain.country.strategy.CountryCreationalAndRetrievalStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserProfileDetailsApplicationServiceImpl implements UserProfileDetailsApplicationService {

    private final CountryCreationalAndRetrievalStrategy countryCreationalAndRetrievalStrategy;

    private final CurrencyCreationalAndRetrievalStrategy currencyCreationalAndRetrievalStrategy;

    private final UserCreationalAndRetrievalStrategy userCreationalAndRetrievalStrategy;

    @Override
    public UserProfileDetailsRS createUserProfileDetails(UserProfileDetailsRQ userProfileDetailsRQ) {

        log.info("Creating user profile details.");

        // check if user exists
        User user = userCreationalAndRetrievalStrategy.retrieveUserById(userProfileDetailsRQ.getUserId());

        // check if user profile already exists
        boolean userProfileExists = userCreationalAndRetrievalStrategy.checkIfUserProfileExistsByUserId(user.getId());

        if (userProfileExists) {

            log.info("User profile already exists for user ID: {}", user.getId());

            throw new UserProfileAlreadyExistsException(HttpStatus.NOT_FOUND, CommonConstants.HTTP_STATUS_USER_PROFILE_ALREADY_EXISTS);
        }

        // check if country exists
        Country country = countryCreationalAndRetrievalStrategy.retrieveCountryById(userProfileDetailsRQ.getCountryId());

        // check if currency exists
        Currency currency = currencyCreationalAndRetrievalStrategy.retrieveCurrencyById(userProfileDetailsRQ.getCurrencyId());

        // save profile details
        UserProfile userProfile = transformUserProfileDetailsRQToUserProfile(userProfileDetailsRQ, country, currency, user);

        UserProfile savedProfile = userCreationalAndRetrievalStrategy.createUserProfileDetails(userProfile);

        log.info("User profile details created successfully.");

        return constructUserProfileDetailsRS(savedProfile);
    }

    /**
     * Transform UserProfileDetailsRQ to UserProfile entity
     *
     * @param userProfileDetailsRQ
     * @param country
     * @param currency
     * @return
     */
    private UserProfile transformUserProfileDetailsRQToUserProfile(UserProfileDetailsRQ userProfileDetailsRQ,
                                                                   Country country, Currency currency, User user) {
        return UserProfile.builder()
                .firstName(userProfileDetailsRQ.getFirstName())
                .lastName(userProfileDetailsRQ.getLastName())
                .addressLine1(userProfileDetailsRQ.getAddressLine1())
                .addressLine2(userProfileDetailsRQ.getAddressLine2())
                .city(userProfileDetailsRQ.getCity())
                .state(userProfileDetailsRQ.getState())
                .language(userProfileDetailsRQ.getLanguage())
                .country(country)
                .currency(currency)
                .phone(userProfileDetailsRQ.getPhone())
                .company(userProfileDetailsRQ.getCompany())
                .user(user)
                .build();
    }

    /**
     * Construct UserProfileDetailsRS from UserProfile entity
     *
     * @param userProfile
     * @return
     */
    private UserProfileDetailsRS constructUserProfileDetailsRS(UserProfile userProfile) {
        return UserProfileDetailsRS.builder()
                .firstName(userProfile.getFirstName())
                .lastName(userProfile.getLastName())
                .language(userProfile.getLanguage())
                .addressLine1(userProfile.getAddressLine1())
                .addressLine2(userProfile.getAddressLine2())
                .city(userProfile.getCity())
                .state(userProfile.getState())
                .build();
    }
}
