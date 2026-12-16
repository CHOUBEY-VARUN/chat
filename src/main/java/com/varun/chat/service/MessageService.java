package com.varun.chat.service;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.varun.chat.model.Message;

@Service
public class MessageService{
  private final Map<Long, Message> messages = new ConcurrentHashMap<>();
  private final AtomicLong messageIdCounter = new AtomicLong(1);
  public Message sendMessage(String sender, String content) {
    long messageId = messageIdCounter.getAndIncrement();
    Message message = new Message(messageId, sender, content, Instant.now());
    messages.put(messageId, message); 
    return message;
  }

  public List<Message> getAllMessages() {
    return new ArrayList<>(messages.values());
  }

  public Optional<Message> getMessageById(Long id) {
    return Optional.ofNullable(messages.get(id));
  }
}