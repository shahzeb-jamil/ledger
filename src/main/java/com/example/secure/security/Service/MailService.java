package com.example.secure.security.Service;

import com.example.secure.security.Entitites.EmailRequest;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class MailService {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private EmailSender emailSender;

    // Queue to manage scheduled emails in memory
    private final ConcurrentLinkedQueue<EmailRequest> emailQueue = new ConcurrentLinkedQueue<>();


    @EventListener(ApplicationReadyEvent.class)
    public void loadPendingEmails() {
        // Query for unsent emails
        List<EmailRequest> unsentEmails = mongoTemplate.find(
                new Query(Criteria.where("sent").is(false)),
                EmailRequest.class,
                "scheduledEmails"
        );

        // Add each unsent email to the queue
        emailQueue.addAll(unsentEmails);

        // Process the queue to send any emails that are due
        processQueue();
    }


    public void saveEmailRequest(EmailRequest emailRequest) {
        // Save to MongoDB and add to queue
        mongoTemplate.save(emailRequest, "scheduledEmails");
        addToQueue(emailRequest);
    }


    private void addToQueue(EmailRequest emailRequest) {
        emailQueue.add(emailRequest);
        processQueue();
    }


    private void processQueue() {
        EmailRequest emailRequest;

        // Process each email in the queue
        while ((emailRequest = emailQueue.poll()) != null) {
            if (shouldSendEmail(emailRequest)) {
                sendScheduledEmail(emailRequest);
            }
        }
    }


    private boolean shouldSendEmail(EmailRequest emailRequest) {
        return emailRequest.getScheduleTime().isBefore(LocalDateTime.now());
    }

    public void sendScheduledEmail(EmailRequest emailRequest) {
        Map<String, Object> model = new HashMap<>();
        model.put("subject", emailRequest.getSubject());
        model.put("message", emailRequest.getMessage());
        model.put("recipient", emailRequest.getRecipient());
        model.put("year", LocalDateTime.now().getYear());

        try {
            emailSender.sendEmail(model, emailRequest.getRecipient());
            markAsSent(emailRequest.getId()); // Mark email as sent in MongoDB
        } catch (Exception e) {
            System.err.println("Failed to send email to " + emailRequest.getRecipient() + ": " + e.getMessage());
            emailQueue.add(emailRequest); // Requeue if sending fails
        }
    }

    private void markAsSent(String emailRequestId) {
        Query query = new Query(Criteria.where("_id").is(emailRequestId));
        Update update = new Update().set("sent", true);
        mongoTemplate.updateFirst(query, update, EmailRequest.class, "scheduledEmails");
    }
}
