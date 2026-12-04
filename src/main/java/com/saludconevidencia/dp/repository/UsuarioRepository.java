package com.saludconevidencia.dp.repository;

import com.saludconevidencia.dp.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Busca un usuario por su nombre de usuario único para realizar el proceso de autenticación de Spring Security
    Optional<Usuario> findByUsername(String username);

    // Comprueba de forma rápida si ya existe un usuario registrado con el username dado (útil en registros o altas)
    boolean existsByUsername(String username);
}