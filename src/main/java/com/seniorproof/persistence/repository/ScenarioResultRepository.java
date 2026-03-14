package com.seniorproof.persistence.repository;

import com.seniorproof.persistence.entity.ScenarioResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ScenarioResultRepository extends JpaRepository<ScenarioResultEntity, UUID> {
    List<ScenarioResultEntity> findBySessionId(UUID sessionId);
}
