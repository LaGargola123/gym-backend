package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.EntradaInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EntradaInventarioRepository extends JpaRepository<EntradaInventario, Long> {
    List<EntradaInventario> findByProductoId(Long productoId);
    List<EntradaInventario> findAllByOrderByFechaDesc();
}