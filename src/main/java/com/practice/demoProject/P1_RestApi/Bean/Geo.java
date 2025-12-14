package com.practice.demoProject.P1_RestApi.Bean;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Geo {

    private String lat;
    private String lng;

}
