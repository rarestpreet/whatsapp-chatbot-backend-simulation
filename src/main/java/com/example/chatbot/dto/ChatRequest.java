package com.example.chatbot.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChatRequest {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "message is required")
    @Size(max = 100, message = "Word limit exceeded. Keep the message below 100 characters.")
    private String message;
}
