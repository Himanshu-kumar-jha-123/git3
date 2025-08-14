package com.example.hello.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greet {

    @GetMapping("/hello")
    public String greet() {
        return  "Welcome to the SpringBoot";
    }

    @GetMapping("/hello2")
    public String greet2() {
        return  "Welcome to the SpringBoot";
    }
}
