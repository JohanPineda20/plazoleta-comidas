package co.com.plazoleta.model.pedido.gateways;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;

import java.util.Optional;
import java.util.Set;

public interface PedidoRepository {
    boolean existePedidoEnProceso(Long clienteId, Long restauranteId, Set<PedidoEstadoEnum> estados);

    Pedido guardarPedido(Pedido pedido);

    Pagina<Pedido> obtenerPedidosPaginado(Paginacion paginacion, PedidoEstadoEnum estado, Long restauranteId);

    Optional<Pedido> obtenerPedidoPorId(Long pedidoId);

    void actualizarPedido(Pedido pedido);

    default Pedido obtenerPedidoPorIdOError(Long pedidoId) {
        return obtenerPedidoPorId(pedidoId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO));
    }
}
