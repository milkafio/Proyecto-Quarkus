package org.quarkus.exchange.rate.error;

public class LimitExceededException extends BusinessException {
    public LimitExceededException(String message) {
        super(message);
    }
}
