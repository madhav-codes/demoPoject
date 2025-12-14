package com.practice.demoProject.P1_RestApi;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class UserUtil {
    public int generateRandomNumber(){
        Random random=new Random();
        return random.nextInt(10);
    }
}
