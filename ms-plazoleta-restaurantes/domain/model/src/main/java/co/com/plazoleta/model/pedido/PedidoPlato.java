package co.com.plazoleta.model.pedido;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class PedidoPlato {
    private Long id;
    private Integer cantidad;
    private BigDecimal precio;
    private Long platoId;
    private Long pedidoId;

    public PedidoPlato(Long platoId, Integer cantidad) {
        this.platoId = platoId;
        this.cantidad = cantidad;
    }
}