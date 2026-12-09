package co.com.plazoleta.jpa.restaurante;

import org.springframework.data.repository.CrudRepository;

public interface RestauranteJpaRepository extends CrudRepository<RestauranteEntity, Long> {
    boolean existsByPropietarioId(Long id);
}