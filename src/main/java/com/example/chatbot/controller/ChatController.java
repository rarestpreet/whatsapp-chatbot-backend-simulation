package com.example.chatbot.controller;

import com.example.chatbot.dto.ChatHistoryResponse;
import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.dto.ChatResponse;
import com.example.chatbot.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
@Tag(name = "Chatbot APIs", description = "Webhook and chat history operations")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/webhook")
    @Operation(
            summary = "Process incoming webhook message",
            description = "Receives user message, generates predefined reply, and persists chat interaction.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Message processed successfully",
                    content = @Content(
                            schema = @Schema(implementation = ChatResponse.class),
                            examples = @ExampleObject(value = "{\"reply\":\"Hello\"}"))),
            @ApiResponse(responseCode = "400", description = "Validation error")
    })
    public ChatResponse webhook(@Valid @RequestBody ChatRequest request) {
        return chatService.processMessage(request);
    }

    @GetMapping("/history")
    @Operation(
            summary = "Get chat history",
            description = "Returns chat history sorted by timestamp ascending. Optional userId filters per user.")
    @ApiResponse(
            responseCode = "200",
            description = "History fetched successfully",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(value = "[{\"id\":1,\"userId\":101,\"message\":\"Hi\",\"reply\":\"Hello\",\"timestamp\":\"2026-04-08T10:00:00\"}]")))
    public List<ChatHistoryResponse> history(@RequestParam(required = false) Long userId) {
        return chatService.getHistory(userId);
    }
}
