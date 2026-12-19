package co.com.plazoleta.jpa.pedido;

import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, Long> {
    boolean existsByClienteIdAndRestauranteIdAndEstadoIn(Long clienteId, Long restauranteId, Set<PedidoEstadoEnum> estados);

    @Query("""
        SELECT p
        FROM PedidoEntity p
        WHERE (:estado IS NULL OR p.estado = :estado)
        AND (:restauranteId IS NULL OR p.restaurante.id = :restauranteId)
    """)
    Page<PedidoEntity> obtenerPedidosPaginado(
            @Param("estado") PedidoEstadoEnum estado,
            @Param("restauranteId") Long restauranteId,
            Pageable pageable
    );

    @Query("""
        SELECT pp
        FROM PedidoPlatoEntity pp
        WHERE pp.pedido.id IN :pedidoIds
    """)
    List<PedidoPlatoEntity> findAllByPedidoIdIn(@Param("pedidoIds") Set<Long> pedidoIds);
}