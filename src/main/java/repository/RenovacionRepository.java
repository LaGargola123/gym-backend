package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.Renovacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RenovacionRepository extends JpaRepository<Renovacion, Long> {
    List<Renovacion> findBySocioId(Long socioId);
    List<Renovacion> findAllByOrderByCreatedAtDesc();
}