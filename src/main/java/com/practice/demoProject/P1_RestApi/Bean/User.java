package com.practice.demoProject.P1_RestApi.Bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Data                     // getters, setters, toString, equals, hashCode
@NoArgsConstructor        // generates no-args constructor
@AllArgsConstructor       // generates all-args constructor
@Builder                  // enables User.builder()
public class User {

    private Long id;
    private String name;
    private String username;
    private String email;
    private Address address;
    private String phone;
    private String website;
    private Company company;

}

