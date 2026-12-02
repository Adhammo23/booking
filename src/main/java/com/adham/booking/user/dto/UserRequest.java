package com.adham.booking.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(@NotBlank(message = "Name is required")String fullName, @NotBlank(message = "Email is Required") @Email String email, @NotBlank(message = "Password is Required") String password) {
}
