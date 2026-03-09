package com.payment.status.mapper;

import com.payment.status.exception.RequestCannotBeNullException;
import com.payment.status.exception.UserNotFoundException;
import com.payment.status.model.User;

import com.payment.status.request.UserRequest;
import com.payment.status.response.UserResponse;
import lombok.extern.slf4j.Slf4j;

import java.security.SecureRandom;


@Slf4j
public class UserMapper {

    public static User createUser(UserRequest userRequest) {

        try {
            if (userRequest == null) throw new RequestCannotBeNullException("Request cannot be empty");

            return User.builder()
                    .firstName(userRequest.getFirstName())
                    .lastName(userRequest.getLastName())
                    .accountNumber(generateAccountNumber())
                    .email(userRequest.getEmail())
                    .phone(userRequest.getPhone())
                    .build();
        } catch (RuntimeException | RequestCannotBeNullException e) {
            throw new RuntimeException(e);
        }

    }

    public static UserResponse updateUser(User user) {
        if (user == null) throw new UserNotFoundException("User is not found");

        return new UserResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getAccountNumber(),
                user.getEmail(),
                user.getPhone()
        );

    }

    public static UserResponse userResponse(User user) {
        if (user == null) throw new UserNotFoundException("User is not found");

        return new UserResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getAccountNumber(),
                user.getEmail(),
                user.getPhone()
        );

    }

    public static long generateAccountNumber() {

        SecureRandom secureRandom = new SecureRandom();

        long upperBound = 1_000_000_000_0L;

        return secureRandom.nextLong(upperBound);

    }


}
