package com.varun.chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.varun.chat.model.Message;

public interface  MessageRepository extends JpaRepository<Message, Long> {
  
}
