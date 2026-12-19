package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.pedido.PedidoPlato;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class PedidoPlatoResponse {
    private Long id;
    private Integer cantidad;
    private BigDecimal precio;
    private Long platoId;

    public PedidoPlatoResponse(PedidoPlato pedidoPlato) {
        this.id = pedidoPlato.getId();
        this.cantidad = pedidoPlato.getCantidad();
        this.precio = pedidoPlato.getPrecio();
        this.platoId = pedidoPlato.getPlatoId();
    }
}