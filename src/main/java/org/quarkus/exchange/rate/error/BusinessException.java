package org.quarkus.exchange.rate.error;

public class BusinessException extends RuntimeException {
    public BusinessException(String message){
        super(message);
    }
}
