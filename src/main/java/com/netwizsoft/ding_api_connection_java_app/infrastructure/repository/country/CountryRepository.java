package com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.country;

import com.netwizsoft.ding_api_connection_java_app.domain.country.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, String> {

    Optional<Country> findByIdAndDeleted(String countryId, boolean deleted);
}
