package com.example.emailer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.emailer.service.EmailService;

@RestController
public class OAuthController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/oauth2callback")
    public ResponseEntity<String> handleOAuthCallback(@RequestParam("code") String code) {
        try {
            emailService.exchangeCode(code);
            return ResponseEntity.ok("<h1>Authorization Successful!</h1><p>You can now go back to the app and retrying sending the email.</p>");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error processing OAuth callback: " + e.getMessage());
        }
    }
}
