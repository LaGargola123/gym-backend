package com.soft.gymbackend.repository;

import com.soft.gymbackend.model.SalidaInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalidaInventarioRepository extends JpaRepository<SalidaInventario, Long> {
    List<SalidaInventario> findByProductoId(Long productoId);
    List<SalidaInventario> findAllByOrderByFechaDesc();
}