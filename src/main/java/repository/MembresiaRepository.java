package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.Membresia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MembresiaRepository extends JpaRepository<Membresia, Long> {
    List<Membresia> findBySocioId(Long socioId);
    Optional<Membresia> findBySocioIdAndEstado(Long socioId, String estado);

    // Socios con membresía próxima a vencer (menos de 7 días)
    @Query("SELECT m FROM Membresia m WHERE m.estado = 'activo' " +
            "AND m.fechaVencimiento BETWEEN :hoy AND :limite")
    List<Membresia> findProximasAVencer(LocalDate hoy, LocalDate limite);
}