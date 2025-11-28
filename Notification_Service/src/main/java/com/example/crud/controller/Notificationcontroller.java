package com.example.crud.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.dto.NotificationRequest;

@RestController
@RequestMapping("/api/notifications")
public class Notificationcontroller {
	@PostMapping("/send")
	 public String sendNotification(@RequestBody NotificationRequest request) {
		System.out.println(request.getToEmail()+":"+request.getMessage());
        return "Notification Sent Successfully (Simulated)";
    }
}
