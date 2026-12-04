package com.saludconevidencia.dp.repository;

import com.saludconevidencia.dp.entity.LogAcceso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LogAccesoRepository extends JpaRepository<LogAcceso, Long> {

    // Consulta los 100 registros de accesos más recientes ordenados descendentemente por fecha para auditorías de seguridad[cite: 16]
    List<LogAcceso> findTop100ByOrderByFechaDesc();
}