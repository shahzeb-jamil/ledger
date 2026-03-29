package com.example.secure.security.Controller;

import com.example.secure.security.Entitites.EmailRequest;
import com.example.secure.security.Entitites.ScheduleResponse;
import com.example.secure.security.Service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@RestController
@RequestMapping("/api/schedule")
public class EmailSchedulerController {

    @Autowired
    private MailService mailService;

    @PostMapping
    public ResponseEntity<ScheduleResponse> scheduleEmail(@RequestBody EmailRequest request) {
        if (request.getScheduleTime() == null) {
            return ResponseEntity.badRequest().body(new ScheduleResponse(false, "Schedule time cannot be null."));
        }

        ZoneId pktZone = ZoneId.of("Asia/Karachi");
        LocalDateTime pktTime = request.getScheduleTime();

        if (pktTime.isBefore(LocalDateTime.now(pktZone))) {
            return ResponseEntity.badRequest().body(new ScheduleResponse(false, "Schedule time must be after the current time."));
        }

        request.setScheduleTime(pktTime);
        mailService.saveEmailRequest(request);
        return ResponseEntity.ok(new ScheduleResponse(true, "Email scheduled successfully!"));
    }
}
