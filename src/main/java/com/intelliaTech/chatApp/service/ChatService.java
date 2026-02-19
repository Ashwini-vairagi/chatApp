package com.intelliaTech.chatApp.service;


import com.intelliaTech.chatApp.dto.ChatMessage;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatService {

    public ChatMessage enrich(ChatMessage msg) {

        String sender = (msg.sender() == null || msg.sender().isBlank()) ? "Anonymous" : msg.sender().trim();
        String content = (msg.content() == null) ? "" : msg.content().trim();

        return new ChatMessage(sender, content, LocalDateTime.now());
    }
}