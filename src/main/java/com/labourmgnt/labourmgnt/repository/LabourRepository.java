package com.labourmgnt.labourmgnt.repository;

import com.labourmgnt.labourmgnt.entities.LabourEntities;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabourRepository extends JpaRepository<LabourEntities, Long> {
}
