package com.group.reply.video_streaming_service.model;
import java.time.LocalDate;
public record UserResponse(
        Long id,
        String username,
        String email,
        LocalDate dob,
        String creditCardNumber
) {}
