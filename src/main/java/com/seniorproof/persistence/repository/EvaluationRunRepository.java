package com.seniorproof.persistence.repository;

import com.seniorproof.persistence.entity.EvaluationRunEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EvaluationRunRepository extends JpaRepository<EvaluationRunEntity, UUID> {
}
