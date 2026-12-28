package co.com.plazoleta.model.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.CambiarEstadoEvento;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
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

    public CambiarEstadoEvento asignarEmpleado(UsuarioAutenticado usuarioAutenticado, Long restauranteId) {
        if (!this.restauranteId.equals(restauranteId)) {
            throw new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO);
        }

        if (this.estado != PedidoEstadoEnum.PENDIENTE) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_PENDIENTE);
        }

        this.empleadoId = usuarioAutenticado.getId();

        return generarCambioEstadoEvento(usuarioAutenticado, true, PedidoEstadoEnum.EN_PREPARACION, null);
    }

    public CambiarEstadoEvento marcarComoListo(UsuarioAutenticado usuarioAutenticado, String pin) {
        if (!usuarioAutenticado.getId().equals(this.empleadoId)) {
            throw new AutorizacionException(MensajesEnum.PEDIDO_NO_ASIGNADO_EMPLEADO);
        }

        if (this.estado != PedidoEstadoEnum.EN_PREPARACION) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_EN_PREPARACION);
        }

        this.pin = pin;

        return generarCambioEstadoEvento(usuarioAutenticado, true, PedidoEstadoEnum.LISTO, MensajesEnum.PEDIDO_LISTO.getMensaje().formatted(pin));
    }

    public CambiarEstadoEvento entregar(UsuarioAutenticado usuarioAutenticado, String pin) {
        if (this.estado != PedidoEstadoEnum.LISTO) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_ESTA_LISTO);
        }

        if (this.pin == null || !this.pin.equals(pin)) {
            throw new ConflictoException(MensajesEnum.PIN_SEGURIDAD_INVALIDO);
        }

        this.fechaEntrega = Instant.now();

        return generarCambioEstadoEvento(usuarioAutenticado, true, PedidoEstadoEnum.ENTREGADO, null);
    }

    public CambiarEstadoEvento cancelar(UsuarioAutenticado usuarioAutenticado) {
        if (!usuarioAutenticado.getId().equals(this.clienteId)) {
            throw new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO);
        }

        if (this.estado != PedidoEstadoEnum.PENDIENTE) {
            throw new ConflictoException(MensajesEnum.PEDIDO_NO_PENDIENTE);
        }

        return generarCambioEstadoEvento(usuarioAutenticado, false, PedidoEstadoEnum.CANCELADO, null);
    }

    private CambiarEstadoEvento generarCambioEstadoEvento(UsuarioAutenticado usuarioAutenticado, boolean esEmpleado, PedidoEstadoEnum nuevoEstado, String mensaje) {
        PedidoEstadoEnum estadoAnterior = this.estado;
        this.estado = nuevoEstado;

        return new CambiarEstadoEvento(
                this.id,
                this.clienteId,
                esEmpleado ? null : usuarioAutenticado.getCorreo(),
                this.fechaEntrega != null ? fechaEntrega : Instant.now(),
                estadoAnterior,
                this.estado,
                this.empleadoId,
                esEmpleado ? usuarioAutenticado.getCorreo() : null,
                mensaje
        );
    }
}