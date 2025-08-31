package com.kamal.SpringSecEx.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String greet(HttpServletRequest request) {
//        System.out.println("Welcome");
        return "vfsdbvsgfdb   abcd  " + request.getSession().getId();
    }
}
