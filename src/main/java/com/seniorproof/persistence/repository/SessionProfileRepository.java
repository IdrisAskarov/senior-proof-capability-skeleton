package com.seniorproof.persistence.repository;

import com.seniorproof.persistence.entity.SessionProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SessionProfileRepository extends JpaRepository<SessionProfileEntity, UUID> {
    Optional<SessionProfileEntity> findTopBySessionIdOrderByCreatedAtDesc(UUID sessionId);
}
