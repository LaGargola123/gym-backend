package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlanRepository extends JpaRepository<Plan, Long> {
    List<Plan> findByTipo(String tipo);
}