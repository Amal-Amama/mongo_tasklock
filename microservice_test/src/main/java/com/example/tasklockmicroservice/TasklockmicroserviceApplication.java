package com.example.tasklockmicroservice;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TasklockmicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TasklockmicroserviceApplication.class, args);
    }

}
