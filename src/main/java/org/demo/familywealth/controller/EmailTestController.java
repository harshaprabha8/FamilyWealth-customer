package org.demo.familywealth.controller;

import lombok.RequiredArgsConstructor;
import org.demo.familywealth.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailTestController {

    private final EmailService emailService;

    @GetMapping("/test")
    public ResponseEntity<String> testEmail(
            @RequestParam String to) {

        emailService.sendEmail(
                to,
                "Family Wealth - Test Email",
                "Hello!\n\n"
                        + "This is a test email from the "
                        + "Family Wealth application.\n\n"
                        + "Email notification service is working successfully.\n\n"
                        + "Regards,\n"
                        + "Family Wealth Team"
        );

        return ResponseEntity.ok(
                "Test email sent successfully to " + to
        );
    }
}