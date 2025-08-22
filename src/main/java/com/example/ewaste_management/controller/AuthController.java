package com.example.ewaste_management.controller;

import com.example.ewaste_management.dto.Signup;
import com.example.ewaste_management.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Component
@RestController
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping(path="/signup")
    public String addUser(@RequestBody Signup signup){
        return authService.addUser(signup.getEmail());

    }
}
