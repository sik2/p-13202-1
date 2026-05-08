package com.spring_mission_v2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class SpringMissionV2Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringMissionV2Application.class, args);
    }

}
