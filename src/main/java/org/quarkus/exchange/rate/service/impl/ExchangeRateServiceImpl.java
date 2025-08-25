package org.quarkus.exchange.rate.service.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.quarkus.exchange.rate.model.ExchangeRateDto;
import org.quarkus.exchange.rate.model.entity.ExchangeRate;
import org.quarkus.exchange.rate.proxy.EApiProxy;
import org.quarkus.exchange.rate.repository.ExchangeRateRepository;
import org.quarkus.exchange.rate.service.ExchangeRateService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@ApplicationScoped
public class ExchangeRateServiceImpl implements ExchangeRateService {
    public static final int LIMIT_CHECK = 10;
    @Inject
    ExchangeRateRepository rateRepository;
    @RestClient
    EApiProxy apiProxy;
    @Override
    public ExchangeRateDto checkExchangeRate(String documentNumber) {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        long countCheck = rateRepository.checkExchangeRate(documentNumber, date);

        if (countCheck>LIMIT_CHECK)
            throw new RuntimeException(String.format("El cliente con DNI %s ya excedió su límite de consultas en el día", documentNumber));
        ExchangeRateDto exchangeRateDto = apiProxy.getExchangeRate(date);
        rateRepository.saveExchangeRate(buildExchangeRate(exchangeRateDto, documentNumber));
        return exchangeRateDto;
    }

    private ExchangeRate buildExchangeRate(ExchangeRateDto exchangeRateDto, String documentNumber) {
        ExchangeRate exchangeRate = new ExchangeRate();
        exchangeRate.setDocumentNumber(documentNumber);
        exchangeRate.setPurchaseAmount(exchangeRateDto.getCompra());
        exchangeRate.setSaleAmount(exchangeRateDto.getVenta());
        exchangeRate.setCheckingDate(LocalDateTime.now());
        return exchangeRate;
    }
}
