package com.springsecurity.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.springsecurity.demo.entity.Users;
import com.springsecurity.demo.repository.UserRepo;

@Service
public class UserService {
    
    @Autowired 
    private UserRepo userRepo;
    @Autowired 
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService JWTService;
    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);

    public Users register(Users user)
    {           
            user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
            userRepo.save(user);
            return user;
    }

    public String verify(Users user) {
    
      Authentication authenticate =   authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        System.out.println("control has reached here");
        if(authenticate.isAuthenticated())
        {
            return JWTService.generateToken(user);
            
        }
        else
        return "Not Success";

    }
}
