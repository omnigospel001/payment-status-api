package com.payment.status.exception;

public class YouCannotSendMoneyToYourselfException extends RuntimeException {
    public YouCannotSendMoneyToYourselfException(String message) {
        super(message);
    }
}
