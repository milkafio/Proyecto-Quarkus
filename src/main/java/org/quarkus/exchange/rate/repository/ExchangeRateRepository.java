package org.quarkus.exchange.rate.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import org.quarkus.exchange.rate.model.entity.ExchangeRate;

@ApplicationScoped
public class ExchangeRateRepository implements PanacheRepository<ExchangeRate> {
    public Long checkExchangeRate(String documentNumber, String date) {
        return find("where documentNumber = :documentNumber and date = :date",
                Parameters.with("documentNumber", documentNumber)
                        .and("date", date))
                .stream().count();
    }

    public void saveExchangeRate(ExchangeRate exchangeRate) {
        persist(exchangeRate);
    }
}
