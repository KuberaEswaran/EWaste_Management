package com.example.ewaste_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Component;

@Component
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;

    SimpleMailMessage mailMessage = new SimpleMailMessage();

    @Value("${spring.mail.username}")
    private String sender;

    int otp = (int)(100000 + (Math.random() * 900000));
    public String verifyEmail(String userMail){
            try {
                mailMessage.setFrom(sender);
                mailMessage.setTo(userMail);
                mailMessage.setText("Your OTP is"+otp);
                mailMessage.setSubject("Ewaste OTP Verification");

                javaMailSender.send(mailMessage);
                System.out.println("Mail Sent Successfully...");
                return "Mail Sent Successfully...";
            }
            catch (Exception e) {
                e.printStackTrace();
                return "Error while Sending Mail";
            }
        }
}
