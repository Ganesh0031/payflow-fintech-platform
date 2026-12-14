package com.example.payflow_backend.repository;

import com.example.payflow_backend.enity.RevokedToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RevokedTokenRepository extends JpaRepository<RevokedToken,Long> {
    boolean existsByTokenHash(String tokenHash);
}
