package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
class HelloController {
    @GetMapping({"/hello", "/owners"})
    Map<String, String> hello(@Value("${LAB_RELEASE:1.0}") String release) {
        return Map.of("message", "Bonjour depuis Spring Boot!", "version", release);
    }
}
