package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.pedido.PedidoPlato;

import lombok.Getter;

@Getter
public class PedidoPlatoResponse {
    private Long id;
    private Long platoId;
    private Integer cantidad;

    public PedidoPlatoResponse(PedidoPlato pedidoPlato) {
        this.id = pedidoPlato.getId();
        this.platoId = pedidoPlato.getPlatoId();
        this.cantidad = pedidoPlato.getCantidad();
    }
}