package com.payment.status.controller;

import com.payment.status.request.TransactionRequest;
import com.payment.status.response.TransactionResponse;
import com.payment.status.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transfer/{id}")
    public ResponseEntity<TransactionResponse> makePayment(@Valid @RequestBody TransactionRequest transactionRequest,
                                                           @PathVariable Long id) {

        return ResponseEntity.ok().body(transactionService.makePayment(id, transactionRequest));
    }
}
