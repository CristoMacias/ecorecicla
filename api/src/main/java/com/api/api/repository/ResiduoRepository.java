package com.api.api.repository;

import com.api.api.entity.Residuo;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para la entidad Residuo, con métodos CRUD.
 */
public interface ResiduoRepository extends JpaRepository<Residuo, String> {
    // CRUD de Residuo (Jpa<Residuo, String>)

}
