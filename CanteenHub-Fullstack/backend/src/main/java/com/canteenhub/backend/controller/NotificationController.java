package com.canteenhub.backend.controller;

import com.canteenhub.backend.entity.Notification;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<List<Notification>> get(@AuthenticationPrincipal AuthPrincipal principal) {
        return ResponseEntity.ok(notificationService.getForUser(Long.valueOf(principal.getId())));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<Notification> markRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markRead(id));
    }
}
