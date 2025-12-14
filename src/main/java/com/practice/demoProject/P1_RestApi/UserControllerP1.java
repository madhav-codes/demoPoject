package com.practice.demoProject.P1_RestApi;

import com.practice.demoProject.P1_RestApi.Bean.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Qualifier("userControllerP1")
@RequestMapping("/api/v1")
public class UserControllerP1 {

    @Autowired
    @Qualifier("userServiceP1")
    UserServiceP1 userService;

    @PostMapping("/users")
    ResponseEntity<List<User>> getUsers(){
        List<User> userList=userService.getUserList();
        return ResponseEntity.ok(userList);
    }

    @PostMapping("/randomUser")
    ResponseEntity<User> getRandomUser(){
        User user=userService.fetchRandomUser();
        return ResponseEntity.ok(user);
    }


}
