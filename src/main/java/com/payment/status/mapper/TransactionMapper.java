package com.payment.status.mapper;

import com.payment.status.enums.Status;
import com.payment.status.exception.UserNotFoundException;
import com.payment.status.model.Transaction;
import com.payment.status.model.User;
import com.payment.status.request.TransactionRequest;
import com.payment.status.response.TransactionResponse;

import java.util.UUID;

public class TransactionMapper {

    public static Transaction makePayment(User user, TransactionRequest transactionRequest) {
        if (transactionRequest == null) throw new NullPointerException("Payload is empty");

        return Transaction.builder()
                .amount(transactionRequest.getAmount())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .accountNumber(user.getAccountNumber())
                .email(user.getEmail())
                .phone(user.getPhone())
                .user(user)
                .transactionId(UUID.randomUUID().toString())
                .remark(transactionRequest.getRemark())
                .build();
    }

    public static TransactionResponse paymentResponse(User user, TransactionRequest transactionRequest) {
        if (user == null) throw new UserNotFoundException("Payload is empty");

        return new TransactionResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getAccountNumber(),
                user.getPhone(),
                Status.PAYMENT_SUCCESSFUL,
                UUID.randomUUID().toString(),
                transactionRequest.getAmount(),
                transactionRequest.getRemark()
        );
    }
}
