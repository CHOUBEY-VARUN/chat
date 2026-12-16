package com.varun.chat.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.varun.chat.dto.MessageResponse;
import com.varun.chat.dto.SendMessage;
import com.varun.chat.model.Message;
import com.varun.chat.service.MessageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(@Valid @RequestBody SendMessage request) {
        Message message = messageService.sendMessage(
                request.sender(),
                request.content()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(MessageResponse.fromMessage(message));
    }

    @GetMapping
    public ResponseEntity<List<MessageResponse>> getAllMessages() {
        List<MessageResponse> messages = messageService.getAllMessages().stream()
                .map(MessageResponse::fromMessage)
                .toList();
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageResponse> getMessageById(@PathVariable Long id) {
        return messageService.getMessageById(id)
                .map(MessageResponse::fromMessage)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
