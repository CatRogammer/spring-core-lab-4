package org.uca.springcorelab4.controller;

import org.uca.springcorelab4.service.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public String sendEmail(@RequestParam String user,
                            @RequestParam String message) {
        notificationService.notifyByEmail(user, message);
        return "Email sent to " + user;
    }

    @PostMapping("/sms")
    public String sendSms(@RequestParam String user,
                          @RequestParam String message) {
        notificationService.notifyBySms(user, message);
        return "SMS sent to " + user;
    }
}