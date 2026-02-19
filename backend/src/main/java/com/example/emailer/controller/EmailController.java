package com.example.emailer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.emailer.model.EmailRequest;
import com.example.emailer.service.EmailService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // Allow React (Vite default port)
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send-email")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request) {
        try {
            emailService.sendEmail(request);
            return ResponseEntity.ok("Email sent successfully via " + request.getMethod());
        } catch (Exception e) {
            e.printStackTrace();
            // Friendly error if auth needed
            if (e.getMessage() != null && e.getMessage().contains("Authorization required")) {
                return ResponseEntity.status(401).body(e.getMessage());
            }
            return ResponseEntity.internalServerError().body("Error sending email: " + e.getMessage());
        }
    }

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
