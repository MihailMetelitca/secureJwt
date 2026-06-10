package com.example.secureJwt.controller;

import com.example.secureJwt.dto.UnlockRequest;
import com.example.secureJwt.model.Role;
import com.example.secureJwt.model.User;
import com.example.secureJwt.repository.UserRepository;
import com.example.secureJwt.service.LoginBlockedService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class AdminController {
    private final UserRepository userRepository;
    private final LoginBlockedService loginBlockedService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully";
    }

    @PostMapping("/unlock")
    public String unlockAccount(@RequestBody UnlockRequest request) {
        loginBlockedService.unLockAccount(request.getUsername());
        return "Account " + request.getUsername() + " unlocked successfully";
    }

    @PutMapping("/users/{id}/role")
    public String changeRole(@PathVariable Long id, @RequestParam String role) {
        User user = userRepository.findById(id).orElseThrow();
        user.setRole(Role.valueOf(role));
        userRepository.save(user);
        return "Role updated successfully";
    }
}
