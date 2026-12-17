package com.varun.chat.dto;

import java.time.Instant;

import com.varun.chat.model.Message;

public record MessageResponse(
        Long id,
        String sender,
        String content,
        Instant createdAt
        ) {

    public static MessageResponse fromMessage(Message message) {
        return new MessageResponse(
                message.getId(),
                message.getSender(),
                message.getContent(),
                message.getCreatedAt()
        );
    }
}
