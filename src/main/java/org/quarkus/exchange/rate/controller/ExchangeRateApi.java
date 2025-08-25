package org.quarkus.exchange.rate.controller;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.quarkus.exchange.rate.model.ExchangeRateDto;
import org.quarkus.exchange.rate.service.ExchangeRateService;

@Path("/exchange")
@ApplicationScoped
public class ExchangeRateApi {
    @Inject
    ExchangeRateService rateService;
    @GET
    @Path("/initiate/{documentNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    public ExchangeRateDto checkExchangeRate(
            @PathParam("documentNumber") String documentNumber
    ){
        return rateService.checkExchangeRate(documentNumber);
    }

}
