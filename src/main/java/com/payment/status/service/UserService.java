package com.payment.status.service;

import com.payment.status.model.User;
import com.payment.status.request.UpdateUserRequest;
import com.payment.status.request.UserRequest;
import com.payment.status.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface UserService {
   User register(UserRequest userRequest);

   List<User> registerMany(List<UserRequest> userRequest);

   UserResponse updateUser(Long id, UpdateUserRequest updateUserRequest);

   UserResponse findById(Long id);

   Page<UserResponse> findAll(Integer page, Integer size);

   void delete(Long id);

}
