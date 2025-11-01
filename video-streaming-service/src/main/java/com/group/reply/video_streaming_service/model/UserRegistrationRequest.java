package com.group.reply.video_streaming_service.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record UserRegistrationRequest(
        // Username: required, alphanumeric, no spaces
        @NotBlank(message = "Username is required")
        @Pattern(regexp = "^[A-Za-z0-9]+$", message = "Username must be alphanumeric with no spaces")
        String username,

        // Password: required, min 8 chars, one uppercase letter and one digit
        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[A-Z])(?=.*\\d).{8,}$",
                message = "Password must be at least 8 characters and include one uppercase letter and one number"
        )
        String password,

        // Email: required and must follow email format
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        // Date of Birth: required, ISO 8601 format (YYYY-MM-DD)
        @NotNull(message = "Date of birth is required")
        LocalDate dob,

        // Credit Card Number: optional, must have 16 digits if provided
        @Pattern(regexp = "^\\d{16}$", message = "Credit card must have exactly 16 digits")
        String creditCardNumber

) {
}
