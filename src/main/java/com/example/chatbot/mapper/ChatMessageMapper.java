package com.example.chatbot.mapper;

import com.example.chatbot.dto.ChatHistoryResponse;
import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.dto.ChatResponse;
import com.example.chatbot.entity.ChatMessage;

public class ChatMessageMapper {

    public static ChatMessage toEntity(ChatRequest request, String reply) {
        return ChatMessage.builder()
                .userId(request.getUserId())
                .message(request.getMessage() == null ? "" : request.getMessage().trim())
                .reply(reply)
                .build();
    }

    public static ChatHistoryResponse toHistoryDto(ChatMessage message) {
        return ChatHistoryResponse.builder()
                .userId(message.getUserId())
                .message(message.getMessage())
                .reply(message.getReply())
                .timestamp(message.getTimestamp())
                .build();
    }

    public static ChatResponse toReplyDto(String reply) {
        return ChatResponse.builder()
                .reply(reply)
                .build();
    }
}
