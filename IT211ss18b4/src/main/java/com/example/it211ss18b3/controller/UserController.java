package com.example.it211ss18b4.controller;

import com.example.it211ss18b4.dto.UpdateRoleRequest;
import com.example.it211ss18b4.entity.User;
import com.example.it211ss18b4.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public User getCurrentUser() {

        return userService.getCurrentUser();
    }

    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public User updateRole(
            @PathVariable Long id,
            @RequestBody UpdateRoleRequest request) {

        return userService.updateRole(
                id,
                request
        );
    }
}