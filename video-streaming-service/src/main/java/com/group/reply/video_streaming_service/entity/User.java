package com.group.reply.video_streaming_service.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


//To create the database tables using the JPA and map the variable to database columns
@Getter
@Entity
@Table(name = "users",
uniqueConstraints = @UniqueConstraint(name = "users_username", columnNames = "username"))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String username;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(nullable = false)
    private LocalDate dob;

    @Column(length = 16)
    private String creditCardNumber;

    //Constructor utilised in UserService to save the user
    public User(String username, String passwordHash, String email, LocalDate dob, String creditCardNumber) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.dob = dob;
        this.creditCardNumber = creditCardNumber;
    }
}

