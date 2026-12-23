package com.varun.chat.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "conversation_members",
        uniqueConstraints = {
            @UniqueConstraint(
                    columnNames = {"conversation_id", "user_id"}
            )
        })
public class ConversationMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @jakarta.persistence.ForeignKey(name = "fk_conversation_member_user"))
    @NotNull
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conversation_id", nullable = false, foreignKey = @jakarta.persistence.ForeignKey(name = "fk_conversation_member_conversation"))
    @NotNull
    private Conversation conversation;

    @Column(name = "joined_at", nullable = false, updatable = false)
    private Instant joinedAt;

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Conversation getConversation() {
        return conversation;
    }

    public Instant getJoinedAt() {
        return joinedAt;
    }

    protected ConversationMember() {
    }

    public ConversationMember(User user, Conversation conversation) {
        this.user = user;
        this.conversation = conversation;
        this.joinedAt = Instant.now();
    }
}
