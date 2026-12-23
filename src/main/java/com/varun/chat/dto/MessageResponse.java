package com.varun.chat.dto;

import java.time.Instant;

import com.varun.chat.model.Message;

public record MessageResponse(
        Long id,
        Long senderId,
        String senderUsername,
        Long conversationId,
        String content,
        Instant createdAt
        ) {

    public static MessageResponse fromMessage(Message message) {
        return new MessageResponse(
                message.getId(),
                message.getSender().getId(),
                message.getSender().getUsername(),
                message.getConversation().getId(),
                message.getContent(),
                message.getCreatedAt()
        );
    }
}
