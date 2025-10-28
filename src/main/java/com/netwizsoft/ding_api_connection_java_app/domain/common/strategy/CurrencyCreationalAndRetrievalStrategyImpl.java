package com.netwizsoft.ding_api_connection_java_app.domain.common.strategy;

import com.netwizsoft.ding_api_connection_java_app.common.CommonConstants;
import com.netwizsoft.ding_api_connection_java_app.domain.common.Currency;
import com.netwizsoft.ding_api_connection_java_app.domain.common.exception.CurrencyNotFoundException;
import com.netwizsoft.ding_api_connection_java_app.infrastructure.repository.common.CurrencyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class CurrencyCreationalAndRetrievalStrategyImpl implements CurrencyCreationalAndRetrievalStrategy {

    private final CurrencyRepository currencyRepository;

    @Override
    public Currency retrieveCurrencyById(String currencyId) {

        log.info("Retrieving currency with id {}", currencyId);

        Optional<Currency> currency = currencyRepository.findByIdAndDeleted(currencyId, false);

        if (currency.isEmpty()) {

            log.info("Currency with id {} not found", currencyId);

            throw new CurrencyNotFoundException(HttpStatus.NOT_FOUND, CommonConstants.HTTP_STATUS_CURRENCY_NOT_FOUND);
        }

        log.info("Retrieved currency with id {}", currencyId);

        return currency.get();
    }
}
