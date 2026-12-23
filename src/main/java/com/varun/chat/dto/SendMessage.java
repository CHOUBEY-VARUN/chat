package com.varun.chat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SendMessage(
        @NotNull
        @Positive
        Long senderId,

        @NotNull
        @Positive
        Long conversationId,

        @Size(max = 2000)
        @NotBlank
        String content
) {}
