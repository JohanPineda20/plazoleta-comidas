package co.com.plazoleta.model.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;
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

    public void asignarEmpleado(Long empleadoId, Long restauranteId) {
        if (!this.restauranteId.equals(restauranteId)) {
            throw new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO);
        }

        if (this.estado != PedidoEstadoEnum.PENDIENTE) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_PENDIENTE);
        }

        this.empleadoId = empleadoId;
        this.estado = PedidoEstadoEnum.EN_PREPARACION;
    }
}