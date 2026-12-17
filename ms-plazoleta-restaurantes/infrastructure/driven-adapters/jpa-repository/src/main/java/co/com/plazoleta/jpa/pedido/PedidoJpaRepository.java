package co.com.plazoleta.jpa.pedido;

import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, Long> {
    boolean existsByClienteIdAndRestauranteIdAndEstadoIn(Long clienteId, Long restauranteId, Set<PedidoEstadoEnum> estados);
}