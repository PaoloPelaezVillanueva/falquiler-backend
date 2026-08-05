package com.flor.alquiler.repository;

import com.flor.alquiler.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long> {
    boolean existsByTelefonoAndIdNot(String telefono, Long id);
    boolean existsByTelefono(String telefono);

}
