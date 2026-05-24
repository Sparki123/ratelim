package com.sparki.ratelim.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetUserController {

    @GetMapping
    public String getUser() {
        return "Hello World";
    }
}
