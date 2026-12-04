package com.saludconevidencia.dp.repository;

import com.saludconevidencia.dp.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {

    // Permite recuperar un rol específico de la base de datos a partir de su nombre literal (ej. "ADMINISTRADOR")
    Optional<Rol> findByNombre(String nombre);
}