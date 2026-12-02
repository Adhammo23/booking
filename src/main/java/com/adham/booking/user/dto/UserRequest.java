package com.adham.booking.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(@NotBlank(message = "Name is required")String fullName, @NotBlank(message = "Email is Required") @Email String email, @NotBlank(message = "Password is Required") @Size(min = 8, max = 72 , message = "Password must be between 8 and 72 ") String password) {
}
