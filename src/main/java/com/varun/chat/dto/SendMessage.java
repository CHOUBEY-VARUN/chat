package com.varun.chat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SendMessage(
        @Size(max = 50)
        @NotBlank
        String sender,
        
        @Size(max = 2000)
        @NotBlank
        String content
        ) {}
