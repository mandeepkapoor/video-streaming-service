package com.group.reply.video_streaming_service.service;

import com.group.reply.video_streaming_service.model.UserRegistrationRequest;
import com.group.reply.video_streaming_service.exceptions.AgeViolationException;
import com.group.reply.video_streaming_service.entity.User;
import com.group.reply.video_streaming_service.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock UserRepository repo;
    @Mock BCryptPasswordEncoder encoder;

    @InjectMocks
    UserService service;

    private UserRegistrationRequest validReq() {
        return new UserRegistrationRequest(
                "Alice01",
                "StrongPass1",
                "alice@example.com",
                LocalDate.now().minusYears(20),
                "4111111111111111"
        );
    }

    @Test
    @DisplayName("register: success - hashes password and saves user")
    void register_success() {
        var req = validReq();

        when(repo.existsByUsername("Alice01")).thenReturn(false);
        when(encoder.encode("StrongPass1")).thenReturn("$bcrypt$hash");
        when(repo.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0, User.class);
            // emulate DB-generated id
            return new User(1L, u.getUsername(), u.getPasswordHash(), u.getEmail(), u.getDob(), u.getCreditCardNumber());
        });

        User saved = service.register(req);

        assertThat(saved.getId()).isEqualTo(1L);
        assertThat(saved.getUsername()).isEqualTo("Alice01");
        assertThat(saved.getPasswordHash()).isEqualTo("$bcrypt$hash");
        verify(repo).existsByUsername("Alice01");
        verify(repo).existsByEmail("alice@example.com");
        verify(encoder).encode("StrongPass1");
        verify(repo).save(any(User.class));
        verifyNoMoreInteractions(repo, encoder);
    }

    @Test
    @DisplayName("register: duplicate username - throws 409 (DataIntegrityViolationException)")
    void register_usernameConflict() {
        var req = validReq();
        when(repo.existsByUsername("Alice01")).thenReturn(true);

        assertThrows(DataIntegrityViolationException.class, () -> service.register(req));

        verify(repo).existsByUsername("Alice01");
        verifyNoMoreInteractions(repo);
        verifyNoInteractions(encoder);
    }

    @Test
    @DisplayName("register: under 18 - throws 403 (AgeViolationException)")
    void register_underAge() {
        var under18 = new UserRegistrationRequest(
                "Bob01", "StrongPass1", "bob@example.com",
                LocalDate.now().minusYears(17), null
        );
        when(repo.existsByUsername("Bob01")).thenReturn(false);

        assertThrows(AgeViolationException.class, () -> service.register(under18));

        verify(repo).existsByUsername("Bob01");
        verify(repo).existsByEmail("bob@example.com");
        verifyNoMoreInteractions(repo);
        verifyNoInteractions(encoder);
    }

    @Test
    @DisplayName("findAll / findWithCreditCard / findWithoutCreditCard delegate to repo")
    void list_helpers_delegate() {
        service.findAll();
        verify(repo).findAll();

        service.findWithCreditCard();
        verify(repo).findByCreditCardNumberIsNotNull();

        service.findWithoutCreditCard();
        verify(repo).findByCreditCardNumberIsNull();

        verifyNoMoreInteractions(repo);
    }
}
