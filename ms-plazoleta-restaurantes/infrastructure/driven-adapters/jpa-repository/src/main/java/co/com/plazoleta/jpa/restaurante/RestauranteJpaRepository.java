package co.com.plazoleta.jpa.restaurante;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RestauranteJpaRepository extends JpaRepository<RestauranteEntity, Long> {
    boolean existsByPropietarioId(Long id);

    Page<RestauranteListadoProjection> findAllBy(Pageable pageable);

    @Query(value = """
        SELECT
            p.id AS pedidoId,
            p.empleado_id AS empleadoId,
            p.fecha AS fechaCreacion,
            p.fecha_entrega AS fechaEntrega,
            ROUND((EXTRACT(EPOCH FROM (p.fecha_entrega - p.fecha)) / 60.0)::NUMERIC, 2)::DOUBLE PRECISION AS duracionMinutos
        FROM pedidos p
        WHERE p.restaurante_id = :restauranteId
          AND p.estado = 'ENTREGADO'
          AND p.empleado_id IS NOT NULL
          AND p.fecha_entrega IS NOT NULL
    """, nativeQuery = true)
    Page<TiempoPedidosEntregadosProjection> obtenerTiempoPedidosEntregados(@Param("restauranteId") Long restauranteId, Pageable pageable);

    @Query(value = """
        SELECT
            p.empleado_id AS empleadoId,
            COUNT(p.id) AS pedidosAtendidos,
            ROUND((AVG(EXTRACT(EPOCH FROM (p.fecha_entrega - p.fecha)) / 60.0))::NUMERIC, 2)::DOUBLE PRECISION AS promedioMinutos
        FROM pedidos p
        WHERE p.restaurante_id = :restauranteId
          AND p.estado = 'ENTREGADO'
          AND p.empleado_id IS NOT NULL
          AND p.fecha_entrega IS NOT NULL
        GROUP BY empleadoId
        ORDER BY promedioMinutos
    """, nativeQuery = true)
    List<RankingEmpleadosProjection> obtenerRankingEmpleados(@Param("restauranteId") Long restauranteId);

    @Query("""
        SELECT r.id
        FROM RestauranteEntity r
        WHERE r.propietarioId = :propietarioId
    """)
    Optional<Long> findByPropietarioId(@Param("propietarioId") Long propietarioId);
}