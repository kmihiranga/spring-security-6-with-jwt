package com.netwizsoft.ding_api_connection_java_app.domain.country.strategy;

import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import com.netwizsoft.ding_api_connection_java_app.domain.country.Country;
import com.netwizsoft.ding_api_connection_java_app.domain.country.exception.CountryNotFoundException;
import com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.country.CountryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryCreationalAndRetrievalStrategyImpl implements CountryCreationalAndRetrievalStrategy {

    private final CountryRepository countryRepository;

    @Override
    public Country retrieveCountryById(String countryId) {

        log.info("Retrieving country with id {}", countryId);

        Optional<Country> country = countryRepository.findByIdAndDeleted(countryId, false);

        if (country.isEmpty()) {

            log.info("Country with id {} not found", countryId);

            throw new CountryNotFoundException(HttpStatus.NOT_FOUND, CommonConstants.HTTP_STATUS_COUNTRY_NOT_FOUND);
        }

        log.info("Country with id {} retrieved successfully", countryId);

        return country.get();
    }
}
