package co.com.plazoleta.jpa.plato;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PlatoJpaRepository extends JpaRepository<PlatoEntity, Long> {

    @Query("""
           SELECT p AS plato, r.propietarioId
           FROM PlatoEntity p
           JOIN p.restaurante r
           WHERE p.id = :platoId
           AND p.activo = true
           """)
    Optional<PlatoConPropietarioProjection> obtenerPlatoConPropietarioById(@Param("platoId") Long platoId);
}
