package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.CorreoEnviado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CorreoEnviadoRepository extends JpaRepository<CorreoEnviado, Long> {
    List<CorreoEnviado> findBySocioId(Long socioId);
    List<CorreoEnviado> findAllByOrderByFechaEnvioDesc();
}