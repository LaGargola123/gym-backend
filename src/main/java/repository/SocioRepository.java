package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.Socio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SocioRepository extends JpaRepository<Socio, Long> {
    List<Socio> findByEstado(String estado);
    List<Socio> findByNombreContainingIgnoreCase(String nombre);
    boolean existsByDni(String dni);
}