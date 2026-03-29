package com.example.secure.security.Entitites;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "scheduledEmails")
public class EmailRequest {
    @Id
    private String id;
    private String subject;
    private String message;
    private LocalDateTime scheduleTime;
    private String recipient;
    private boolean sent = false;  // New field to track if email is sent
}
