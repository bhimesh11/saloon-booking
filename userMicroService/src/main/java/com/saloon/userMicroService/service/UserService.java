package com.saloon.userMicroService.service;

import com.saloon.userMicroService.model.User;
import org.springframework.boot.autoconfigure.security.SecurityProperties;

import java.util.List;

public interface UserService {
    User createUser(User user);

    User getUserById(Long id) throws Exception;

    List<User> getAllUsers();

    User getUserFromJwt(String jwt) throws Exception;

    boolean deleteUser(Long id) throws Exception;

    User updateUser(Long id, User user) throws Exception;
}
