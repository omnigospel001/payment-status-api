package com.payment.status.serviceimpl;

import com.payment.status.enums.Status;
import com.payment.status.exception.LowerAmountException;
import com.payment.status.exception.UserNotFoundException;
import com.payment.status.exception.YouCannotSendMoneyToYourselfException;
import com.payment.status.mapper.TransactionMapper;
import com.payment.status.model.User;
import com.payment.status.repository.TransactionRepository;
import com.payment.status.repository.UserRepository;
import com.payment.status.request.TransactionRequest;
import com.payment.status.response.TransactionResponse;
import com.payment.status.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    private static final BigDecimal MINIMUM_DEPOSIT = new BigDecimal("100");

    public TransactionServiceImpl(UserRepository userRepository, TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public TransactionResponse makePayment(Long id, TransactionRequest transactionRequest) {

        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));

        if (transactionRequest.getAmount().doubleValue() <= MINIMUM_DEPOSIT.doubleValue())
        {
            throw new LowerAmountException("Amount must be greater than 100");
        }

        //I'm checking if the user is sending money to himself
        User userVerified = YouCannotSendMoneyToYourself(id, transactionRequest);

        //
        transactionRepository.save(TransactionMapper.makePayment(userVerified, transactionRequest));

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


    //
    public User YouCannotSendMoneyToYourself(Long id, TransactionRequest transactionRequest) {

        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));

        if (transactionRequest.getAccountNumber().equals(user.getAccountNumber()))
        {
            throw new YouCannotSendMoneyToYourselfException("You Cannot Send Money To Yourself");
        }
        return user;

    }

}
