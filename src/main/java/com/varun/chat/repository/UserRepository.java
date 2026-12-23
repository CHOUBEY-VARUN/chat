package com.varun.chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.varun.chat.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
  
}
