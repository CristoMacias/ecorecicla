package com.api.api.repository;

import com.api.api.entity.Centro;
import org.springframework.data.jpa.repository.JpaRepository;

/** * Repositorio para la entidad Centro.
 * Proporciona métodos CRUD y consultas personalizadas para gestionar los centros de reciclaje.
 */
public interface CentroRepository extends JpaRepository<Centro, String> {
    // CRUD de Centro (JpaRepository<Centro, String>)
}
