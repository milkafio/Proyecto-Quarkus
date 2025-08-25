package org.quarkus.exchange.rate.model.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TIPO_CAMBIO")
@Data
public class ExchangeRate extends PanacheEntity {
    @Id
    @Column(name = "ID_EXCHANGE_RATE")
    private String idExchangeRate;
    @Column(name = "DOCUMENT_NUMBER")
    private String documentNumber;
    @Column(name = "PURCHASE_AMOUNT")
    private BigDecimal purchaseAmount;
    @Column(name = "SALE_AMOUNT")
    private BigDecimal saleAmount;
    @Column(name = "CHECKING_DATE")
    private LocalDateTime checkingDate;

}
