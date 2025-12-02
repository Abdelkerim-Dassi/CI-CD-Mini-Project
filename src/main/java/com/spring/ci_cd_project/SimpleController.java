package com.spring.ci_cd_project;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {

    //test

    @Value("${app.message:Hello from Spring Boot}")
    private String message;

    @GetMapping("/hello")
    public String hello() {
        return message;
    }
}
