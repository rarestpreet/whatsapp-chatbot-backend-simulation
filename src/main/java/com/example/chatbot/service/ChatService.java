package com.example.chatbot.service;

import com.example.chatbot.dto.ChatHistoryResponse;
import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.dto.ChatResponse;
import com.example.chatbot.entity.ChatMessage;
import com.example.chatbot.entity.ReplyRule;
import com.example.chatbot.mapper.ChatMessageMapper;
import com.example.chatbot.repository.ChatMessageRepository;
import com.example.chatbot.repository.ReplyRuleRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private static final Logger logger = LoggerFactory.getLogger(ChatService.class);

    private final ChatMessageRepository chatMessageRepository;
    private final ReplyRuleRepository replyRuleRepository;

    public ChatResponse processMessage(ChatRequest request) {
        String incomingMessage = request == null ? null : request.getMessage();
        String normalized = normalize(incomingMessage);
        String reply = generateReply(normalized);

        ChatMessage chatMessage = ChatMessageMapper.toEntity(request, reply);
        chatMessageRepository.save(chatMessage);

        return ChatMessageMapper.toReplyDto(reply);
    }

    public List<ChatHistoryResponse> getHistory(Long userId) {
        List<ChatMessage> messages = userId == null
                ? chatMessageRepository.findAllByOrderByTimestampAsc()
                : chatMessageRepository.findByUserIdOrderByTimestampAsc(userId);

        return messages.stream()
                .map(ChatMessageMapper::toHistoryDto)
                .toList();
    }

    private String normalize(String message) {
        return message == null ? "" : message.trim().toLowerCase();
    }

    private String generateReply(String normalizedMessage) {
        if (normalizedMessage.isBlank()) {
            return getReplyOrFallback("invalid", "Invalid message");
        }

        return replyRuleRepository.findByKeyword(normalizedMessage)
                .map(ReplyRule::getReply)
                .orElseGet(() -> getReplyOrFallback("default", "Sorry, I don't understand"));
    }

    private String getReplyOrFallback(String keyword, String fallback) {
        return replyRuleRepository.findByKeyword(keyword)
                .map(ReplyRule::getReply)
                .orElse(fallback);
    }
}
