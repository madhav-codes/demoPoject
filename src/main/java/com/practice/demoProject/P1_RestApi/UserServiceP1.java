package com.practice.demoProject.P1_RestApi;

import com.practice.demoProject.P1_RestApi.Bean.User;
import com.practice.demoProject.exceptionHandler.ApiCallException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
@Qualifier("userServiceP1")
public class UserServiceP1 {

    @Value("${thirdPartyUsersUrl}")
    String API_URL;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    UserUtil userUtil;

    public List<User> getUserList() {
        try{
            User[] users=restTemplate.getForObject(API_URL,User[].class);
            if(users==null) {
                throw new ApiCallException("Received null response from external API");
            }
            return Arrays.asList(users);
        }
        catch(RestClientException ex) {
            throw new RestClientException("Failed to fetch data from API", ex);
        }
    }

    public User fetchRandomUser(){
        try{
            ResponseEntity<User[]> response=restTemplate.exchange(API_URL, HttpMethod.GET,null,User[].class);
            User[] users=response.getBody();
            if(users==null){
                throw new ApiCallException("Received null response from external API");
            }
            int r= userUtil.generateRandomNumber();
            return users[r];
        }
        catch(RestClientException ex) {
            throw new RestClientException("Failed to fetch data from API", ex);
        }
    }
}
