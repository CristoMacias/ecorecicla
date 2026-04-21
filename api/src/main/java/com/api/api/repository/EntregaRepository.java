package com.api.api.repository;

import com.api.api.entity.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio para la entidad Entrega, con métodos CRUD y consultas personalizadas.
 */
public interface EntregaRepository extends JpaRepository<Entrega, String> {
    // CRUD de Entrega + query fetch para reporte mensual (items + residuo)
    @Query("""
    select e
    from Entrega e
    where e.centro.idCentro = :idCentro
    and e.fecha_hora between :inicio and :fin
    """)
    List<Entrega> findEntregasReporteMensual(
            @Param("idCentro") String idCentro,
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin);
}
