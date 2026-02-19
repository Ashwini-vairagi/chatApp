package com.intelliaTech.chatApp.dto;

import java.time.LocalDateTime;

public record ChatMessage(
        String sender,
        String content,
        LocalDateTime time
) {}
