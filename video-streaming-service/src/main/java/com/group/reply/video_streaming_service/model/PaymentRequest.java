package com.group.reply.video_streaming_service.model;

import jakarta.validation.constraints.*;

public record PaymentRequest(
        // Credit Card Number: must have exactly 16 digits
        @NotBlank(message = "Credit card number is required")
        @Pattern(regexp = "^\\d{16}$", message = "Credit card number must have exactly 16 digits")
        String creditCardNumber,

        // Amount: integer only, max 3 digits, positive (>0)
        @NotNull(message = "Amount is required")
        @Min(value = 1, message = "Amount must be at least 1")
        @Max(value = 999, message = "Amount must not exceed 999")
        Integer amount
) {}
