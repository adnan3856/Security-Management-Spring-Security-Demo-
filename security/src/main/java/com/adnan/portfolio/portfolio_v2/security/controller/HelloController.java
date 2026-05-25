package com.adnan.portfolio.portfolio_v2.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/")
public class HelloController {
    
    @GetMapping
    public String greet(HttpServletRequest request) {
        // getSession(false) prevents forcing the creation of a new session if one doesn't exist
        var session = request.getSession(false);
        String sessionId = (session != null) ? session.getId() : "No active session";
        return "Hello World: get Session Id: " + sessionId;
    }
}
