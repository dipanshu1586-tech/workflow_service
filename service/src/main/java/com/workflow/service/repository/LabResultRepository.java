package com.workflow.service.repository;

import com.workflow.service.entity.LabResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabResultRepository extends JpaRepository<LabResultEntity, Long> {
}
