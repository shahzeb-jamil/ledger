package com.example.secure.security.Service;

import com.example.secure.security.Entitites.EmailRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
public class EmailScheduler {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private MailService mailService;

  //  @Scheduled(fixedRate = 60000)  // Runs every 1 minute
    public void checkAndSendScheduledEmails() {
        // Define the time zone for Karachi
        ZoneId pktZone = ZoneId.of("Asia/Karachi");

        // Create a query to find emails that are unsent and due to be sent
        Query query = new Query();
        query.addCriteria(Criteria.where("scheduleTime").lte(LocalDateTime.now(pktZone)));
        query.addCriteria(Criteria.where("sent").is(false));

        // Fetch all email requests that match the criteria
        List<EmailRequest> dueEmails = mongoTemplate.find(query, EmailRequest.class, "scheduledEmails");

        // Send each due email and mark it as sent
        for (EmailRequest emailRequest : dueEmails) {
            try {
                mailService.sendScheduledEmail(emailRequest);
                emailRequest.setSent(true);  // Mark as sent
                mongoTemplate.save(emailRequest, "scheduledEmails");  // Update in database
            } catch (Exception e) {
                System.err.println("Failed to send email to: " + emailRequest.getRecipient() + ", Error: " + e.getMessage());
            }
        }
    }
}
