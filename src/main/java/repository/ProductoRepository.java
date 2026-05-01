package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoria(String categoria);
    List<Producto> findByStockActualLessThanEqual(Integer cantidad);
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}