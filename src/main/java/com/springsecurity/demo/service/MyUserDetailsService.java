package com.springsecurity.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.springsecurity.demo.entity.Users;
import com.springsecurity.demo.entity.UserPrincipal;
import com.springsecurity.demo.repository.UserRepo;


@Service
public class MyUserDetailsService implements UserDetailsService {

@Autowired
private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO Auto-generated 

        Users user = userRepo.findByUsername(username);
        if(user == null)
        {
        System.out.println("user not found");
        throw new UsernameNotFoundException("user not found");
        
    }
    System.out.printf("user  found : %s \n",  user.getUsername());

   return new UserPrincipal(user);

    }

    
    
    
}
