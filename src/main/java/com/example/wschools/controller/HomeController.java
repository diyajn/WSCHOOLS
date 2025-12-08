package com.example.wschools.controller;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.wschools.entity.Contact;
import com.example.wschools.service.ContactService;
import com.example.wschools.service.OtpService;
import com.example.wschools.service.SendGridService;


@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api")
public class HomeController {

    @Autowired
    private ContactService contactService;
    
    @Autowired
    private SendGridService sendGridService;
    
    @Autowired
    private OtpService otpService;
    
    
    @PostMapping("/contact")
    public ResponseEntity<String> saveContact(@RequestBody Contact contact) {
    	 contactService.saveContact(contact);
         return ResponseEntity.ok("Saved successfully");
    }
    
    
    @GetMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam("email") String email) {
        Random random = new Random();
        int otp = 1000 + random.nextInt(9000);
        System.out.println(otp);
        String subject = "Verify Email for WSCHOOLS";
        String message = "" + "<div style='border:1px solid #e2e2e2; padding:20px'>" + "<h1>" + "OTP IS: " + "<b>" + otp
				+ "</b>" + "</h1>" + "</div>";

        boolean sent = sendGridService.sendHtmlEmail(email, subject, message);
        if (sent) {
            otpService.storeOtp(email, otp);
            return ResponseEntity.ok("OTP sent to " + email);
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Failed to send OTP");
    }
    

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody Map<String, Object> payload) {

        String email = (String) payload.get("email");
        Integer otpInput=(Integer)payload.get("otp");
        Integer otpStored = otpService.getOtp(email);

        System.out.println("optInput"+otpInput);
        System.out.println("optStored"+otpStored);
        
        if (otpStored == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("OTP expired or not generated");
        }

        if (!otpStored.equals(otpInput)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Wrong OTP");
        }

        otpService.removeOtp(email); // remove after successful verification

        return ResponseEntity.ok("OTP verified");
    }
    
    @PostMapping("/notify-admin")
    public ResponseEntity<String> notifyAdmin(@RequestBody Contact data) {

        String subject = "New Contact Form Submission on WSCHOOLS";

        String msg = "<div style='font-family: Arial, sans-serif; "
                + "border:1px solid #ddd; padding:18px; border-radius:8px; "
                + "background:#fafafa;'>"

                + "<h2 style='color:#2d6cdf; margin-bottom:10px;'>📩 New Contact Form Submission</h2>"

                + "<hr style='border:0; border-top:1px solid #ccc; margin:10px 0;'/>"

                + "<p><b>Date:</b> " + LocalDate.now()+ "</p>"
                + "<p><b>Time:</b> " + LocalTime.now()+ "</p>"

                + "<hr style='border:0; border-top:1px solid #ccc; margin:10px 0;'/>"

                + "<p><b>Name:</b> " + data.getName() + "</p>"
                + "<p><b>Email:</b> " + data.getEmail() + "</p>"
                + "<p><b>Mobile:</b> " + data.getMobile() + "</p>"

                + "<p style='margin-top:10px;'><b>Message:</b><br>"
                + "<div style='background:#fff; padding:10px; border:1px solid #ddd; "
                + "border-radius:6px;'>" + data.getMessage() + "</div></p>"

                + "<hr style='border:0; border-top:1px solid #ccc; margin:10px 0;'/>"

                + "<p style='font-size:14px; color:#555;'>This email was sent automatically from the Contact Form on your website.</p>"

                + "</div>";
        sendGridService.sendHtmlEmail("wschoolsofficials@gmail.com", subject, msg);
        return ResponseEntity.ok("Admin notified");
    }



    

}



