package com.netwizsoft.ding_api_connection_java_app.domain.country.strategy;

import com.netwizsoft.ding_api_connection_java_app.domain.country.Country;

public interface CountryCreationalAndRetrievalStrategy {

    Country retrieveCountryById(String countryId);
}
