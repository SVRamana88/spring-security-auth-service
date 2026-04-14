package com.svr.spring_security_auth_service.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, you are authenticated!";
    }
}