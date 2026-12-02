package com.adham.booking.user.dto;

import com.adham.booking.user.User;

import java.time.Instant;

public record UserResponse(
        String name,
        String email,
        String role
) {
    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getFullName(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}
