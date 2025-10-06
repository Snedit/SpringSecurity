package com.springsecurity.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springsecurity.demo.entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {
    
    Users findByUsername(String username);
}
