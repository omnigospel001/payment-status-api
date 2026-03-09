package com.payment.status.serviceimpl;

import com.payment.status.exception.UserNotFoundException;
import com.payment.status.mapper.UserMapper;
import com.payment.status.model.User;
import com.payment.status.repository.UserRepository;
import com.payment.status.request.UpdateUserRequest;
import com.payment.status.request.UserRequest;
import com.payment.status.response.UserResponse;
import com.payment.status.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public User register(UserRequest userRequest) {
       return userRepository.save(UserMapper.createUser(userRequest));
    }

    @Override
    public List<User> registerMany(List<UserRequest> userRequests) {

        List<User> users = userRequests.stream()
                .map(UserMapper::createUser)
                .toList();

        return userRepository.saveAll(users);
    }

    @Override
    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest updateUserRequest) {
       User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));

        //
        user.setFirstName(updateUserRequest.getFirstName());
        user.setLastName(updateUserRequest.getLastName());
        user.setEmail(updateUserRequest.getEmail());
        user.setPhone(updateUserRequest.getPhone());

       return UserMapper.updateUser(user);
    }

    @Override
    @Transactional
    public UserResponse findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
       return UserMapper.userResponse(user);
    }

    @Override
    @Transactional
    public Page<UserResponse> findAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<User> users = userRepository.findAll(pageable);

        return users.map(UserMapper::userResponse);

    }

    @Override
    public void delete(Long id) {
      User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("No user not available to delete"));
      userRepository.delete(user);
      log.info("User with id: {} is deleted", id );
    }
}
