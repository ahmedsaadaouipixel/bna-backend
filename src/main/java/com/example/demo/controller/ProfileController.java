package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.payload.PasswordChangeRequest;
import com.example.demo.service.UserService;
import com.example.demo.security.services.UserDetailsImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private UserService userService;

    // 👤 GET PROFILE
    @GetMapping
    public ResponseEntity<User> getProfile(@AuthenticationPrincipal UserDetailsImpl userDetails) {

        String username = userDetails.getUsername();

        User user = userService.getUserByUsername(username);

        return ResponseEntity.ok(user);
    }

    // ✏️ UPDATE PROFILE
    @PutMapping
    public ResponseEntity<User> updateProfile(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                              @RequestBody User updatedUser) {

        String username = userDetails.getUsername();

        User user = userService.getUserByUsername(username);

        // mise à jour des champs
        if (updatedUser.getFirstName() != null) user.setFirstName(updatedUser.getFirstName());
        if (updatedUser.getLastName() != null) user.setLastName(updatedUser.getLastName());
        if (updatedUser.getPhone() != null) user.setPhone(updatedUser.getPhone());

        User savedUser = userService.updateUser(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                null
        );

        return ResponseEntity.ok(savedUser);
    }

    // 🔐 CHANGE PASSWORD
    @PutMapping("/password")
    public ResponseEntity<String> changePassword(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                                 @RequestBody PasswordChangeRequest request) {

        String username = userDetails.getUsername();

        userService.changePassword(username, request);

        return ResponseEntity.ok("Mot de passe modifié avec succès");
    }
}