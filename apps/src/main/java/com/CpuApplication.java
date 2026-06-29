package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class CpuApplication {

    public static void main(String[] args) {
        SpringApplication.run(CpuApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Application Running";
    }

    @GetMapping("/cpu")
    public String cpu() {

        long sum = 0;

        for (long i = 0; i < 3_000_000_000L; i++) {
            sum += i;
        }

        return "CPU Work Completed : " + sum;
    }
}