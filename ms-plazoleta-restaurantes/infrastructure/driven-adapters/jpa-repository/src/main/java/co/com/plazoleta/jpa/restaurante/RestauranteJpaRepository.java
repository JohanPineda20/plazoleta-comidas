package co.com.plazoleta.jpa.restaurante;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteJpaRepository extends JpaRepository<RestauranteEntity, Long> {
    boolean existsByPropietarioId(Long id);
}