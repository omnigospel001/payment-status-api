package com.payment.status.exception;

public class LowerAmountException extends RuntimeException {
    public LowerAmountException(String message) {
        super(message);
    }
}
