package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findBySocioId(Long socioId);
    List<Pago> findByMembresiaId(Long membresiaId);
}