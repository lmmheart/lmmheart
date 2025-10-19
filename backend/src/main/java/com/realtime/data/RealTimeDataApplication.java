package com.realtime.data;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class RealTimeDataApplication {
    public static void main(String[] args) {
        SpringApplication.run(RealTimeDataApplication.class, args);
    }
}
