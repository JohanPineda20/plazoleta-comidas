package co.com.plazoleta.model.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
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
    private String pin;
    private List<PedidoPlato> platos;
    private Long restauranteId;
    private Long empleadoId;
    private Long clienteId;
    private Instant fechaEntrega;

    public Pedido(Long clienteId, Long restauranteId, List<PedidoPlato> platos) {
        this.clienteId = clienteId;
        this.restauranteId = restauranteId;
        this.fecha = Instant.now();
        this.estado = PedidoEstadoEnum.PENDIENTE;
        this.platos = platos;
    }

    public Pedido(Long id, PedidoEstadoEnum estado, Instant fecha, List<PedidoPlato> platos,
                  Long restauranteId, Long empleadoId, Long clienteId) {
        this.id = id;
        this.estado = estado;
        this.fecha = fecha;
        this.platos = platos;
        this.restauranteId = restauranteId;
        this.empleadoId = empleadoId;
        this.clienteId = clienteId;
    }

    public Pedido(Long id, PedidoEstadoEnum estado, Instant fecha, String pin,
                  Long restauranteId, Long empleadoId, Long clienteId) {
        this.id = id;
        this.estado = estado;
        this.fecha = fecha;
        this.pin = pin;
        this.restauranteId = restauranteId;
        this.empleadoId = empleadoId;
        this.clienteId = clienteId;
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

    public void marcarComoListo(Long empleadoId, String pin) {
        if (!empleadoId.equals(this.empleadoId)) {
            throw new AutorizacionException(MensajesEnum.PEDIDO_NO_ASIGNADO_EMPLEADO);
        }

        if (this.estado != PedidoEstadoEnum.EN_PREPARACION) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_EN_PREPARACION);
        }

        this.pin = pin;
        this.estado = PedidoEstadoEnum.LISTO;
    }

    public void entregar(String pin) {
        if (this.estado != PedidoEstadoEnum.LISTO) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_ESTA_LISTO);
        }
        if (this.pin == null || !this.pin.equals(pin)) {
            throw new ConflictoException(MensajesEnum.PIN_SEGURIDAD_INVALIDO);
        }
        this.estado = PedidoEstadoEnum.ENTREGADO;
        this.fechaEntrega = Instant.now();
    }

    public void cancelar(Long clienteId) {
        if (!this.clienteId.equals(clienteId)) {
            throw new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO);
        }
        if (this.estado != PedidoEstadoEnum.PENDIENTE) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_PENDIENTE);
        }
        this.estado = PedidoEstadoEnum.CANCELADO;
    }
}