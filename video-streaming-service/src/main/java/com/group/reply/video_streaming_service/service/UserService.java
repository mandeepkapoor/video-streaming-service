package com.group.reply.video_streaming_service.service;

import com.group.reply.video_streaming_service.model.UserRegistrationRequest;
import com.group.reply.video_streaming_service.exceptions.AgeViolationException;
import com.group.reply.video_streaming_service.entity.User;
import com.group.reply.video_streaming_service.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }


    public User register(UserRegistrationRequest req) {
        // 409 if username already taken
        if (repo.existsByUsername(req.username())) {
            throw new DataIntegrityViolationException("Username already used");
        }

        if (repo.existsByEmail(req.email())){
            throw new DataIntegrityViolationException("Email already used");
        }

        // 403 if under 18
        if (!isOver18(req.dob())) {
            throw new AgeViolationException("User must be 18+");
        }

        // Hash the password securely
        String hash = encoder.encode(req.password());

        // Persist new user
        User user = new User(
                req.username(),
                hash,
                req.email(),
                req.dob(),
                req.creditCardNumber()
        );
        return repo.save(user);
    }

    private boolean isOver18(LocalDate dob) {
        return Period.between(dob, LocalDate.now()).getYears() >= 18;
    }

    public List<User> findAll() {
        return repo.findAll();
    }
    public List<User> findWithCreditCard() {
        return repo.findByCreditCardNumberIsNotNull();
    }
    public List<User> findWithoutCreditCard() {
        return repo.findByCreditCardNumberIsNull();
    }
}
