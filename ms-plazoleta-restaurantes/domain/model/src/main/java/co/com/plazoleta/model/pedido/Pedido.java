package co.com.plazoleta.model.pedido;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    private Long id;
    private PedidoEstadoEnum estado;
    private Instant fecha;
    private List<PedidoPlato> platos;
    private Long restauranteId;
    private Long empleadoId;
    private Long clienteId;

    public Pedido(Long clienteId, Long restauranteId, List<PedidoPlato> platos) {
        this.clienteId = clienteId;
        this.restauranteId = restauranteId;
        this.fecha = Instant.now();
        this.estado = PedidoEstadoEnum.PENDIENTE;
        this.platos = platos;
    }
}
