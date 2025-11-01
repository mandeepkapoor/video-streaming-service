package com.group.reply.video_streaming_service.exceptions;

public class AgeViolationException extends RuntimeException{
    public AgeViolationException(String message) {
        super(message);
    }
}
