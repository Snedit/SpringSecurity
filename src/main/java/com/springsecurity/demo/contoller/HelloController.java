package com.springsecurity.demo.contoller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloController {

    @GetMapping("/")
    public String getMethodName(HttpServletRequest requServlet) {
        
        return new String("Welcome to Snedit's" + " \n Your session ID is :  " + requServlet.getSession().getId());
    }
    
    
}