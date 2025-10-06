package com.springsecurity.demo.contoller;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import com.springsecurity.demo.entity.Student;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class StudentController {
    private List<Student> students = new ArrayList<>(List.of(



        new Student (1, "Soham", 90),
        new Student (2, "Rahul", 100),
        new Student (3, "Sonam", 80)


    ));

    @GetMapping("/students")
    public List<Student> getStudents() {
        
        return students;
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(HttpServletRequest request)
    {
        return (CsrfToken) request.getAttribute("_csrf");
    }
    
    @PostMapping("/students")
    public Student postMethodName(@RequestBody Student studentData) {
        //TODO: process POST request
        students.add(studentData);   
        return studentData;
    }
    
}