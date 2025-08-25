package com.saloon.userMicroService.service;

import com.saloon.userMicroService.payload.response.dto.*;
import org.springframework.cloud.bootstrap.encrypt.KeyProperties;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class KeyCloakService {
    private static final String KEYCLOCK_BASE_URL = "http://localhost:8080";
    private static final String KEYCLOCK_ADMIN_API = KEYCLOCK_BASE_URL + "/admin/realms/master/users";
    private static final String ACCESS_TOKEN = KEYCLOCK_BASE_URL + "/realms/master/protocol/openid-connect/token";
    private static final String CLIENT_ID = "saloon-booking-client";
    private static final String CLIENT_SECRET = "FnhH3FyFPErTzTu7vgYnDKEvKI2SJuTo";
    private static final String GRANT_TYPE = "password";
    private static final String SCOPE = "openid email profile";
    private static final String username = "charannanda";
    private static final String password = "Easy@7044";
    private static final String clientId = "6ef50326-efa9-47e8-9e47-a7601366587d";
    private final RestTemplate restTemplate;
    private final KeyProperties keyProperties;


    public KeyCloakService(RestTemplate restTemplate, KeyProperties keyProperties) {
        this.restTemplate = restTemplate;
        this.keyProperties = keyProperties;
    }

    public void createUser(SignupDTO signupDTO) throws Exception {
        String ACCESS_TOKEN = getAdminAccessTokenResponse(
                username,
                password,
                GRANT_TYPE, null).getAccessToken();

        System.out.println("access token: " + ACCESS_TOKEN);

        Credential credential = new Credential();
        credential.setTemporary(false);
        credential.setType("password");
        credential.setValue(signupDTO.getPassword());

        UserRequest userRequest = new UserRequest();
        userRequest.setUsername(signupDTO.getUserName());
        userRequest.setEmail(signupDTO.getEmail());
        userRequest.setEnabled(true);
        userRequest.setLastName(signupDTO.getFirstName());
        userRequest.setFirstName(signupDTO.getFirstName());
        userRequest.getCredentials().add(credential);




        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.setBearerAuth(ACCESS_TOKEN);

        HttpEntity<UserRequest> httpEntity = new HttpEntity<UserRequest>(userRequest, httpHeaders);

        ResponseEntity<String> response = restTemplate.exchange(KEYCLOCK_ADMIN_API,
                HttpMethod.POST,
                httpEntity,
                String.class);

        if (response.getStatusCode() == HttpStatus.CREATED) {
            System.out.println("User created successfully");

            KeycloakUserDTO USER = fetchFirstUserByUserName(signupDTO.getUserName(), ACCESS_TOKEN);

            KeycloakRole role = getRoleByName(clientId, ACCESS_TOKEN, signupDTO.getRole().toString());

            List<KeycloakRole> roles = new ArrayList<>();
            roles.add(role);
            for(KeycloakRole str : roles)
            {
                System.out.println(str);
            }
            System.out.println("Roles " + roles.size());

            assignRoleToUser(USER.getId(), clientId, roles, ACCESS_TOKEN);
        } else {
            System.out.println("User creation failed");
            throw new RuntimeException(response.getBody());

        }
    }

    public TokenResponse getAdminAccessTokenResponse(String username,
                                                     String password,
                                                     String grantType,
                                                     String refreshToken) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
        requestBody.add("grant_type", grantType);
        System.out.println(grantType);
        if(grantType.equals("password"))
        {
            requestBody.add("username", username);
            requestBody.add("password", password);
        }else{
            requestBody.add("refresh_token", refreshToken);
        }


        requestBody.add("client_id", CLIENT_ID);
        requestBody.add("client_secret", CLIENT_SECRET);
        requestBody.add("scope", SCOPE);


        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);


        ResponseEntity<TokenResponse> response = restTemplate.exchange(ACCESS_TOKEN,
                HttpMethod.POST,
                requestEntity,
                TokenResponse.class);

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {

            return response.getBody();
        }

        throw new Exception("Failed to obtain access token");

    }

    public KeycloakRole getRoleByName(String clientId, String token, String Role) throws Exception {
        {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            String URL = KEYCLOCK_BASE_URL + "/admin/realms/master/clients/" + clientId + "/roles/" + Role;


            HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(headers);


            ResponseEntity<KeycloakRole> response = restTemplate.exchange(URL,
                    HttpMethod.GET,
                    requestEntity,
                    KeycloakRole.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {

                return response.getBody();
            }

            throw new Exception("Failed to obtain access token");

        }
    }

    public KeycloakUserDTO fetchFirstUserByUserName(String username, String token) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String URL = KEYCLOCK_BASE_URL + "/admin/realms/master/users?username=" + username;


        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(headers);


        ResponseEntity<KeycloakUserDTO[]> response = restTemplate.exchange(URL,
                HttpMethod.GET,
                requestEntity,
                KeycloakUserDTO[].class);

        KeycloakUserDTO[] users = response.getBody();

        if (users != null && users.length > 0) {

            return users[0];
        }

        throw new Exception("throw user not found");
    }

    public void assignRoleToUser(String userId,
                                 String clientId,
                                 List<KeycloakRole> rolesList, String token) throws Exception {

        String url = KEYCLOCK_BASE_URL+"/admin/realms/master/users/" + userId +
                "/role-mappings/clients/" + clientId;

        System.out.println("URL is " + url);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);

        HttpEntity<List<KeycloakRole>> requestEntity = new HttpEntity<>(rolesList, headers);

        try {
            System.out.println("Try");

            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

        }

       catch (Exception e) {
            throw new Exception("Failed to assign role" + e.getMessage(), e);
        }
    }

    public KeycloakUserDTO fetchUserProfileByJwt(String jwt) throws Exception {
        System.out.println("keycloak profile token "+ jwt);
       String URL = KEYCLOCK_BASE_URL+"/realms/master/protocol/openid-connect/userinfo";
       HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
       headers.set("Authorization", jwt);


       HttpEntity<List<KeycloakRole>> requestEntity = new HttpEntity<>(headers);

       try{
           ResponseEntity<KeycloakUserDTO> response = restTemplate.exchange(URL,
                   HttpMethod.POST,
                   requestEntity,
                   KeycloakUserDTO.class);
           return response.getBody();
       }catch(Exception e)
       {
           System.out.println("Failed to fetch user details: " + e.getMessage());
           throw new Exception("Failed to fetch user details: " + e.getMessage());
       }
    }
}
