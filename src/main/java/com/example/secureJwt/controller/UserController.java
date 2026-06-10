package com.example.secureJwt.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/profile")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('SUPER_ADMIN')")
    public String getProfile() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return "User profile: " + Objects.requireNonNull(auth).getName();
    }

    @GetMapping("/public-data")
    @PreAuthorize("permitAll()")
    public String getPublicData() {
        return "This is public data available to everyone";
    }
}
