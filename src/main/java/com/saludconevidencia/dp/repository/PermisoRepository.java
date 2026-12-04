package com.saludconevidencia.dp.repository;

import com.saludconevidencia.dp.entity.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PermisoRepository extends JpaRepository<Permiso, Long> {

    // Localiza un permiso concreto en base a su nombre clave para asignarlo o validarlo
    Optional<Permiso> findByNombre(String nombre);
}