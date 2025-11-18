package com.practice.demoProject.P1_USER;

import com.practice.demoProject.Bean.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/users")
    ResponseEntity<List<User>> getUsers(){
        List<User> userList=userService.getUserList();
        return ResponseEntity.ok(userList);
    }

    @PostMapping("/random/user")
    ResponseEntity<List<User>> getRandomUser(){
        List<User> userList=userService.getUserList();
        return ResponseEntity.ok(userList);
    }


}
