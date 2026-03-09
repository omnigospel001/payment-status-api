package com.payment.status.service;


import com.payment.status.request.TransactionRequest;
import com.payment.status.response.TransactionResponse;

public interface TransactionService {

    TransactionResponse makePayment(Long id, TransactionRequest paymentRequest);

}
