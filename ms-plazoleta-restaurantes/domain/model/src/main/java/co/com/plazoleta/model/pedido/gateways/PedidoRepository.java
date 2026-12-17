package co.com.plazoleta.model.pedido.gateways;

import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;

import java.util.Set;

public interface PedidoRepository {
    boolean existePedidoEnProceso(Long clienteId, Long restauranteId, Set<PedidoEstadoEnum> estados);

    Pedido guardarPedido(Pedido pedido);
}
