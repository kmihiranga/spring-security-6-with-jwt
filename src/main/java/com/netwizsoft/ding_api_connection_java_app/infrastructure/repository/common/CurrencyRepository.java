package com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.common;

import com.netwizsoft.ding_api_connection_java_app.domain.common.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, String> {

    Optional<Currency> findByIdAndDeleted(String currencyId, boolean deleted);
}
