package org.quarkus.exchange.rate.proxy;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.quarkus.exchange.rate.model.ExchangeRateDto;

@RegisterRestClient(configKey = "e-api")
@Path("/tipo-cambio")
public interface EApiProxy {
    @GET
    @Path("/{fecha}.json")
    ExchangeRateDto getExchangeRate(
            @PathParam("fecha") String fecha
    );
}
