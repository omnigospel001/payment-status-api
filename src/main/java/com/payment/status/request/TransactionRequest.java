package com.payment.status.request;


import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {


    @Positive(message = "Amount must be positive")
    @Min(value = 100, message = "Amount is too low")
    @Max(value = 500_000_000, message = "Amount is too high")
    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    @NotNull(message = "Account number is required")
    @Positive(message = "Must be positive number")
    private Long accountNumber;

    @Lob
    private String remark;


}
