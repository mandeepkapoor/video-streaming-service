package com.group.reply.video_streaming_service.service;

import com.group.reply.video_streaming_service.model.PaymentRequest;
import com.group.reply.video_streaming_service.exceptions.NotFoundException;
import com.group.reply.video_streaming_service.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {
    @Mock
    UserRepository users;
    @InjectMocks
    PaymentService service;

    @Test
    @DisplayName("process: card exists → completes without exception")
    void process_success() {
        var req = new PaymentRequest("4111111111111111", 250);
        when(users.existsByCreditCardNumber("4111111111111111")).thenReturn(true);

        assertDoesNotThrow(() -> service.process(req));

        verify(users).existsByCreditCardNumber("4111111111111111");
        verifyNoMoreInteractions(users);
    }

    @Test
    @DisplayName("process: card not found  throws NotFoundException (404)")
    void process_cardNotFound() {
        var req = new PaymentRequest("9999999999999999", 250);
        when(users.existsByCreditCardNumber("9999999999999999")).thenReturn(false);

        assertThrows(NotFoundException.class, () -> service.process(req));

        verify(users).existsByCreditCardNumber("9999999999999999");
        verifyNoMoreInteractions(users);
    }
}
