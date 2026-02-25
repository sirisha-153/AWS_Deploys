package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CseController {

    @GetMapping("/home")
    public String disk() {
        return "Designed By 23MH1A05I7";
    }

    @GetMapping("/cse")
    public String disk2() {
        return "Welcome to cse";
    }
}