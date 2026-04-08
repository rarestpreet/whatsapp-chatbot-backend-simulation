package com.example.chatbot.repository;

import com.example.chatbot.entity.ChatMessage;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@NullMarked
@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findAllByOrderByTimestampAsc();

    List<ChatMessage> findByUserIdOrderByTimestampAsc(Long userId);
}
