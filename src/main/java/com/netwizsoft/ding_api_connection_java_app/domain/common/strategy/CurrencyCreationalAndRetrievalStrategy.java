package com.netwizsoft.ding_api_connection_java_app.domain.common.strategy;

import com.netwizsoft.ding_api_connection_java_app.domain.common.Currency;

public interface CurrencyCreationalAndRetrievalStrategy {

    Currency retrieveCurrencyById(String currencyId);
}
