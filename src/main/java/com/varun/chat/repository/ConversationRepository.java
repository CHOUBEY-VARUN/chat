package com.varun.chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.varun.chat.model.Conversation;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
  
}
