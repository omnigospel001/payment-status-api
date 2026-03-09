package com.payment.status.enums;

import lombok.Getter;

@Getter
public enum Status {
    PAYMENT_IN_PROGRESS,
    PAYMENT_SUCCESSFUL,
    PAYMENT_FAILED,
    PAYMENT_CANCEL
}
