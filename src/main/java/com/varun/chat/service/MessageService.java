package com.varun.chat.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.varun.chat.model.Conversation;
import com.varun.chat.model.Message;
import com.varun.chat.model.User;
import com.varun.chat.repository.ConversationMemberRepository;
import com.varun.chat.repository.ConversationRepository;
import com.varun.chat.repository.MessageRepository;
import com.varun.chat.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;
import com.varun.chat.dto.MessageResponse;
import java.util.stream.Collectors;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ConversationRepository conversationRepository;
    private final ConversationMemberRepository conversationMemberRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository, ConversationRepository conversationRepository, ConversationMemberRepository conversationMemberRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.conversationRepository = conversationRepository;
        this.conversationMemberRepository = conversationMemberRepository;
    }

    @Transactional
    public MessageResponse sendMessage(Long senderId, Long conversationId, String content) {
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Sender not found"
                ));

        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Conversation not found"
                ));

        boolean isMember = conversationMemberRepository.existsByConversation_IdAndUser_Id(conversationId, senderId);
        if (!isMember) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Sender is not a member of the conversation"
            );
        }

        Message message = new Message(sender, conversation, content);

        Message savedMessage = messageRepository.save(message);

        return MessageResponse.fromMessage(savedMessage);
    }

    @Transactional(readOnly = true)
    public List<MessageResponse> getAllMessages() {
        return messageRepository.findAll().stream()
                .map(MessageResponse::fromMessage)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<MessageResponse> getMessageById(Long id) {
        return messageRepository.findById(id).map(MessageResponse::fromMessage);
    }
}
