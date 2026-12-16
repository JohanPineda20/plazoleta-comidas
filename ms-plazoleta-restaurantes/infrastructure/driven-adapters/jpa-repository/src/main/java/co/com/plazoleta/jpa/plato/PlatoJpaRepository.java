package co.com.plazoleta.jpa.plato;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PlatoJpaRepository extends JpaRepository<PlatoEntity, Long> {

    @Query("""
           SELECT p AS plato, r.propietarioId AS propietarioId
           FROM PlatoEntity p
           JOIN p.restaurante r
           WHERE p.id = :platoId
           """)
    Optional<PlatoConPropietarioProjection> obtenerPlatoConPropietarioById(@Param("platoId") Long platoId);

    @EntityGraph(attributePaths = {"categoria"})
    @Query("""
       SELECT p
       FROM PlatoEntity p
       WHERE p.restaurante.id = :restauranteId
         AND p.activo = true
         AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
       """)
    Page<PlatoEntity> obtenerPlatosDeRestaurantePaginados(@Param("restauranteId") Long restauranteId, @Param("categoriaId") Long categoriaId, Pageable pageable);
}