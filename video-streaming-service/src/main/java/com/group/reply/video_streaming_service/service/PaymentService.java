package com.group.reply.video_streaming_service.service;

import com.group.reply.video_streaming_service.model.PaymentRequest;
import com.group.reply.video_streaming_service.exceptions.NotFoundException;
import com.group.reply.video_streaming_service.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final UserRepository users;

    public PaymentService(UserRepository users) {
        this.users = users;
    }

    public void process(PaymentRequest req) {
        // 404 if the card is not registered to any user
        if (!users.existsByCreditCardNumber(req.creditCardNumber())) {
            throw new NotFoundException("Credit card not registered");
        }
    }
}
