package com.example.secureJwt.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/moderator")
public class ModeratorController {
    @GetMapping("/content")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('SUPER_ADMIN')")
    public String moderateContent() {
        return "Moderator content management";
    }

    @PostMapping("/content/approve")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('SUPER_ADMIN')")
    public String approveContent(@RequestParam Long contentId) {
        return "Content " + contentId + " approved";
    }

    @DeleteMapping("/content/reject")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('SUPER_ADMIN')")
    public String rejectContent(@RequestParam Long contentId) {
        return "Content " + contentId + " rejected";
    }
}
