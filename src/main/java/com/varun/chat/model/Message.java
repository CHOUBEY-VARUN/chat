package com.varun.chat.model;

import java.time.Instant;

public record Message(
        Long id,
        String sender,
        String content,
        Instant createdAt
        ) {}
