package com.springsecurity.demo.contoller;

import org.springframework.web.bind.annotation.RestController;

import com.springsecurity.demo.entity.Users;
import com.springsecurity.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user){
        return userService.register(user) ;

    }
    @PostMapping("/login")
    public String login(@RequestBody Users user)
    {
           

        // using the service layer to verify

        return userService.verify(user);
        
    }
}