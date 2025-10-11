package com.springsecurity.demo.service;

import java.security.Key;
import java.util.*;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;
import com.springsecurity.demo.entity.Users;    
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {
    
    
    private String secretKey =  "";

    public JWTService(){
        try {
            
            KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
            SecretKey sk = keyGen.generateKey();
            secretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
        } catch (Exception e) {
            // TODO: handle exception
            throw new RuntimeException(e);
        }
        }

     public String generateToken(Users user){
        Map<String , Object> claims = new HashMap<>();
        return Jwts.builder()
        .claims()
        .add(claims)
        .subject(user.getUsername())
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30 ))
        .and()
        .signWith(getKey())
        .compact();
     }

     private Key getKey() {
        byte[] keybytes = Decoders.BASE64.decode(secretKey); 
        return Keys.hmacShaKeyFor(keybytes);

    }
}
