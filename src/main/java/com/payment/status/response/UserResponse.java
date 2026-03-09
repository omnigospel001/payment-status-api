package com.payment.status.response;

public record UserResponse(
        String firstName,
        String lastName,
        Long accountNumber,
        String email,
        String phone)
{ }
