package com.payment.status.response;

import com.payment.status.enums.Status;

import java.math.BigDecimal;

public record TransactionResponse(
        String firstName,
        String lastName,
        Long accountNumber,
        String phone,
        Status status,
        String transactionId,
        BigDecimal amount,
        String remark) {
}
