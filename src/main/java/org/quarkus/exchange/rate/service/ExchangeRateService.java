package org.quarkus.exchange.rate.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.quarkus.exchange.rate.model.ExchangeRateDto;

public interface ExchangeRateService {
    ExchangeRateDto checkExchangeRate(String documentNumber);
}
