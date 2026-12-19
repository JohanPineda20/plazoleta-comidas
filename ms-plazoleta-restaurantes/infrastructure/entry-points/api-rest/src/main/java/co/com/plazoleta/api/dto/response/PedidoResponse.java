package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
public class PedidoResponse {
    private Long id;
    private PedidoEstadoEnum estado;
    private Instant fecha;
    private Long clienteId;
    private List<PedidoPlatoResponse> platos;

    public PedidoResponse(Pedido pedido) {
        this.id = pedido.getId();
        this.estado = pedido.getEstado();
        this.fecha = pedido.getFecha();
        this.clienteId = pedido.getClienteId();
        this.platos = pedido.getPlatos()
                .stream()
                .map(PedidoPlatoResponse::new)
                .toList();
    }
}
