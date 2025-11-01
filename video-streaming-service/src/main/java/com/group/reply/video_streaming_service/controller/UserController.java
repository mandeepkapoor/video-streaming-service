package com.group.reply.video_streaming_service.controller;

import com.group.reply.video_streaming_service.model.UserRegistrationRequest;
import com.group.reply.video_streaming_service.model.UserResponse;
import com.group.reply.video_streaming_service.entity.User;
import com.group.reply.video_streaming_service.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) {
        this.service = service;
    }

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @PostMapping
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRegistrationRequest req) {
        User saved = service.register(req);

        log.info("User post request received - username={}, email={}",
                req.username(), req.email());
        UserResponse body = toResponse(saved);
        return ResponseEntity
                .created(URI.create("/users/" + saved.getId()))
                .body(body);
    }

    // Maps entity -> response DTO to avoid leaking internal fields
    private static UserResponse toResponse(User u) {
        return new UserResponse(
                u.getId(),
                u.getUsername(),
                u.getEmail(),
                u.getDob(),
                u.getCreditCardNumber()
        );
    }


    @GetMapping
    public ResponseEntity<List<UserResponse>> list(
            @RequestParam(value = "creditCard", required = false) String creditCard) {

        List<User> users;

        if (creditCard == null) {
            users = service.findAll(); // simple passthrough to repo.findAll()
        } else if (creditCard.equalsIgnoreCase("yes")) {
            users = service.findWithCreditCard();
        } else if (creditCard.equalsIgnoreCase("no")) {
            users = service.findWithoutCreditCard();
        } else {
            // invalid query value 400
            throw new IllegalArgumentException("creditCard must be 'Yes' or 'No'");
        }

        List<UserResponse> body = users.stream()
                .map(u -> new UserResponse(
                        u.getId(), u.getUsername(), u.getEmail(), u.getDob(), u.getCreditCardNumber()))
                .toList();

        return ResponseEntity.ok(body);
    }

}
