package com.springsecurity.demo.config;

import java.security.AuthProvider;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Autowired
    private  UserDetailsService userDetailsService;

    @Autowired
    private JWTFilter jwtFilter;
    
    // SecurityConfig(UserDetailsService userDetailsService) {
    //     this.userDetailsService = userDetailsService;
    // }
    

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity)throws Exception
     {

      
         // disable the csrf
         // this is known as builder pattern

        return httpSecurity
        .csrf(customizer -> customizer.disable())
         // access will be denied after this 
         .authorizeHttpRequests(r-> r
         
         .requestMatchers("/register", "/login")
         .permitAll()
         .anyRequest().authenticated())

        // we can include the form login auth with this
        // .formLogin(Customizer.withDefaults())

        // if we want to do this from postman or hoppscoth(REST ACCESS)
        .httpBasic(Customizer.withDefaults())
        
        // how to make the http stateless
        .sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        
           // basically means before using the UPAF filter use the JWTFilter

        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
      

        // this is what implements the security build
        .build();

    }

    // @Bean
    // public UserDetailsService userDetailsService()
    // {
    //     UserDetails user1 = User
    //     .withDefaultPasswordEncoder()
    //     .username("snedit")
    //     .password("s123")
    //     .roles("USER")
    //     .build();
        
    //     UserDetails user2 = User
    //     .withDefaultPasswordEncoder()
    //     .username("pipi")
    //     .password("p123")
    //     .roles("USER")
    //     .build();


    //     // an inbulit class that implements UserDetailsService

    //     return new InMemoryUserDetailsManager(user1, user2);
    //     // press ctrl + InMemoryUserDetailsManager to view the details

    // }


    @Bean
    public AuthenticationProvider authenticationProvider(){
        // it is an interface (Again :( )
        DaoAuthenticationProvider provider  = new DaoAuthenticationProvider();
        // provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance() ); // no encoding is used
        provider.setPasswordEncoder( new BCryptPasswordEncoder(12)); // BCrypt is used

        provider.setUserDetailsService(userDetailsService);
        return provider;


    }
    @Bean 
    public AuthenticationManager authenticationManager (AuthenticationConfiguration authenticationConfig) throws Exception
    {
        return authenticationConfig.getAuthenticationManager();
        
    } 
}
