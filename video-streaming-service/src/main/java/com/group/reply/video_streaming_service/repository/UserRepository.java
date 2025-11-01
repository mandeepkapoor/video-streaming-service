package com.group.reply.video_streaming_service.repository;

import com.group.reply.video_streaming_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository <User, Long> {
    boolean existsByUsername(String username);
    List<User> findByCreditCardNumberIsNotNull();
    List<User> findByCreditCardNumberIsNull();
    boolean existsByCreditCardNumber(String creditCardNumber);
    boolean existsByEmail(String email);
}
