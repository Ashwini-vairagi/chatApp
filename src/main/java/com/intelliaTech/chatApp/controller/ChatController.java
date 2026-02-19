package com.intelliaTech.chatApp.controller;


import com.intelliaTech.chatApp.dto.ChatMessage;
import com.intelliaTech.chatApp.service.ChatService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // client sends to: /app/chat.send
    // server broadcasts to: /topic/public
    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessage send(ChatMessage message) {
        return chatService.enrich(message);
    }
}
