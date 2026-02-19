package com.example.emailer.model;

public class EmailRequest {
    private String to;
    private String subject;
    private String body;
    private String method; // "SMTP" or "GMAIL_API"

    // Getters and Setters
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
}
