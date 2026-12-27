package co.com.plazoleta.jpa.restaurante;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestauranteEmpleadoJpaRepository extends JpaRepository<RestauranteEmpleadoEntity, Long> {
    Optional<RestauranteEmpleadoEntity> findByEmpleadoId(Long empleadoId);

    boolean existsByRestauranteIdAndEmpleadoId(Long restauranteId, Long empleadoId);
}