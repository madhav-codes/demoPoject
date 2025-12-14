package com.practice.demoProject.P2_JWTImpl.services;

import com.practice.demoProject.P2_JWTImpl.entities.User;
import com.practice.demoProject.P2_JWTImpl.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> allUsers() {
        List<User> users = new ArrayList<>();

//        userRepository.findAll().forEach(users::add);
        for(User u:userRepository.findAll()){
            users.add(u);
        }

        return users;
    }
}
