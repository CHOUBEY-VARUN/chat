package com.varun.chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.varun.chat.model.ConversationMember;

public interface ConversationMemberRepository extends JpaRepository<ConversationMember, Long> {
  boolean existsByConversation_IdAndUser_Id(
    Long conversationId, Long userId
);
}
