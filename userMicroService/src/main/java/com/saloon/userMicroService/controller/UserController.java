package com.saloon.userMicroService.controller;

import com.saloon.userMicroService.model.User;
import com.saloon.userMicroService.repository.UserRepository;
import com.saloon.userMicroService.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private final UserService userService;

    @PostMapping("/api/users")
    public ResponseEntity<User> createUser(@RequestBody @Valid User user) {
        User Userfetched = userService.createUser(user);
        return new ResponseEntity<>(Userfetched, HttpStatus.CREATED);
    }

    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getUser() {
        List<User> user = userService.getAllUsers();
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping("/api/users/{userId}")
    public ResponseEntity<User> getUser(@PathVariable("userId") Long id) throws Exception {

        User user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user,
                                           @PathVariable Long id) throws Exception {
        User userFetch = userService.updateUser(id, user);
        return new ResponseEntity<>(userFetch, HttpStatus.OK);
    }

    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) throws Exception {
        boolean status = userService.deleteUser(id);
        if (status == true) {
            return new ResponseEntity<>("User Delete", HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<>("User not found", HttpStatus.OK);

    }
    @GetMapping("/api/users/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization")String jwt) throws Exception{

        User user = userService.getUserFromJwt(jwt);
return new ResponseEntity<>(user, HttpStatus.OK);
    }
}


