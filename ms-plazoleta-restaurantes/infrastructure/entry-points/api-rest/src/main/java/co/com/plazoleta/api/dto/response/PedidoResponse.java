package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.PedidoPlato;
import lombok.Getter;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class PedidoResponse {
    private Long id;
    private PedidoEstadoEnum estado;
    private Instant fecha;
    private List<PedidoPlatoResponse> platos;

    public PedidoResponse(Pedido pedido) {
        this.id = pedido.getId();
        this.estado = pedido.getEstado();
        this.fecha = pedido.getFecha();
        this.platos = pedido.getPlatos()
                .stream()
                .map(PedidoPlatoResponse::new)
                .collect(Collectors.toList());
    }
}
