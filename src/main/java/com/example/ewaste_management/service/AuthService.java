package com.example.ewaste_management.service;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

@Component
public class AuthService {

    @Autowired
    private EmailService emailService;
    public String addUser(String userMail){

        return emailService.verifyEmail(userMail);
    }
}
