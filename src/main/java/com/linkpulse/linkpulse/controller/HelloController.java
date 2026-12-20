package com.linkpulse.linkpulse.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/ping")
    public String ping(){
        return Thread.currentThread().getName();
    }
    @GetMapping("/time")
    public Instant time(){
        Instant now = Instant.now();
        return now;
    }
}
