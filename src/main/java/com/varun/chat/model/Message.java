package com.varun.chat.model;
import java.time.Instant;

import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;  
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;


@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Size(max = 50)@NotBlank
    @Column(name = "sender", nullable = false,length = 50)
    private String sender;
    @Size(max = 2000)@NotBlank
    @Column(name = "content", nullable = false,length = 2000)
    private String content;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

        public Long getId() {
                return id;
        }

        public String getSender() {
                return sender;
        }

        public String getContent() {
                return content;
        }

        public Instant getCreatedAt() {
                return createdAt;
        }
    
    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.createdAt = Instant.now();
    }

    protected Message() {}
}
