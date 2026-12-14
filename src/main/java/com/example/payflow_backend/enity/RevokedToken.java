package com.example.payflow_backend.enity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "revoked_tokens")
public class RevokedToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,unique=true,length = 64)
    private String tokenHash;
    @Column(nullable = false)
    private LocalDateTime expireAt;

    public RevokedToken() {
    }

    public RevokedToken(Long id, String tokenHash, LocalDateTime expireAt) {
        this.id = id;
        this.tokenHash = tokenHash;
        this.expireAt = expireAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public void setTokenHash(String tokenHash) {
        this.tokenHash = tokenHash;
    }

    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(LocalDateTime expireAt) {
        this.expireAt = expireAt;
    }
}
