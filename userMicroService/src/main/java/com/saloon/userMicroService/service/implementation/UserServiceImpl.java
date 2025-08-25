package com.saloon.userMicroService.service.implementation;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saloon.userMicroService.model.User;
import com.saloon.userMicroService.payload.response.dto.KeycloakUserDTO;
import com.saloon.userMicroService.repository.UserRepository;
import com.saloon.userMicroService.service.KeyCloakService;
import com.saloon.userMicroService.service.UserService;
import jdk.jshell.spi.ExecutionControl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final KeyCloakService keyCloakService;


    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) throws Exception {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            return user.get();
        }
        throw new Exception("User Not Found");
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserFromJwt(String jwt) throws Exception {
//        if (jwt.startsWith("Bearer ")) {
//            jwt = jwt.substring(7);
//        }
//        DecodedJWT decodedJWT = JWT.decode(jwt);
//        String userName = decodedJWT.getClaim("prifeferred_username").toString();
//        if(userName==null || userName.isEmpty())
//        {
//            throw new RuntimeException("Invalid JWT");
//        }
//        String adminToken = keyCloakService.getAdminAccessTokenResponse( "charannanda", "Easy@7044", "password", null).getAccessToken();
        KeycloakUserDTO keycloakUserDTO = keyCloakService.fetchUserProfileByJwt(jwt);

        User user = userRepository.findByEmail(keycloakUserDTO.getEmail());
        System.out.println(user.toString());
      //  ObjectMapper ob = new ObjectMapper();
//        String prettyUserJson = ob.writerWithDefaultPrettyPrinter().writeValueAsString(user);
//        System.out.println(prettyUserJson.toString());
//        user.setUserName(keycloakUserDTO.getUserName());
//        user.setEmail(keycloakUserDTO.getEmail());
//        user.setFullName(keycloakUserDTO.getFirstName() + " " + keycloakUserDTO.getLastName());

       return user;
    }


    @Override
    public boolean deleteUser(Long id) throws Exception {
        boolean result = false;
        Optional<User> otp = userRepository.findById(id);
        if (otp.isEmpty()) {
            throw new Exception("User not found with UUID: " + id);
        }
        userRepository.deleteById(id);
        result = true;
        return result;
    }

    @Override
    public User updateUser(Long id, User user) throws Exception {
        Optional<User> otp = userRepository.findById(id);
        if (otp.isEmpty()) {
            throw new Exception("User not found with UUID: " + id);
        }
        User existingUser = otp.get();
        existingUser.setFullName(user.getFullName());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());
        return userRepository.save(existingUser);
    }


}
