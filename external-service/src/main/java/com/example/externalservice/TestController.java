package com.example.externalservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/test/{code}")
    public String test(@PathVariable String code) {
        return "OK " + code;

    }

}