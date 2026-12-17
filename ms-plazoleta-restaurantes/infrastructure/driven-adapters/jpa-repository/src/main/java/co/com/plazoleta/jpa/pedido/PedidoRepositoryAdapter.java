package co.com.plazoleta.jpa.pedido;

import co.com.plazoleta.jpa.plato.PlatoJpaRepository;
import co.com.plazoleta.jpa.restaurante.RestauranteJpaRepository;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.PedidoPlato;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
@RequiredArgsConstructor
public class PedidoRepositoryAdapter implements PedidoRepository {

    private final PedidoJpaRepository pedidoJpaRepository;
    private final RestauranteJpaRepository restauranteJpaRepository;
    private final PlatoJpaRepository platoJpaRepository;

    @Override
    public boolean existePedidoEnProceso(Long clienteId, Long restauranteId, Set<PedidoEstadoEnum> estados) {
        return pedidoJpaRepository.existsByClienteIdAndRestauranteIdAndEstadoIn(clienteId, restauranteId, estados);
    }

    @Override
    public Pedido guardarPedido(Pedido pedido) {
        try {
            PedidoEntity pedidoEntity = new PedidoEntity(pedido, restauranteJpaRepository.getReferenceById(pedido.getRestauranteId()));

            for (PedidoPlato pedidoPlato : pedido.getPlatos()) {
                PedidoPlatoEntity pedidoPlatoEntity = new PedidoPlatoEntity(pedidoPlato, platoJpaRepository.getReferenceById(pedidoPlato.getPlatoId()));
                pedidoEntity.agregarPlato(pedidoPlatoEntity);
            }

            PedidoEntity pedidoGuardado = pedidoJpaRepository.saveAndFlush(pedidoEntity);
            return pedidoGuardado.convertirADominio();
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.CLIENTE_YA_TIENE_PEDIDO_EN_PROCESO);
        }
    }
}