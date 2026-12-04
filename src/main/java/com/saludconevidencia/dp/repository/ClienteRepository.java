package com.saludconevidencia.dp.repository;

import com.saludconevidencia.dp.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    @Query("SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :texto, '%')) OR LOWER(c.correo) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<Cliente> buscarClientes(@Param("texto") String texto);

}