package org.quarkus.exchange.rate.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExchangeRateDto {
    private String fecha;
    private BigDecimal sunat;
    private BigDecimal compra;
    private BigDecimal venta;
}
