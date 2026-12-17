package com.varun.chat.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.varun.chat.model.Message;
import com.varun.chat.repository.MessageRepository;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message sendMessage(String sender, String content) {
        Message message = new Message(sender, content);
        return messageRepository.save(message);
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Optional<Message> getMessageById(Long id) {
        return messageRepository.findById(id);
    }
}
