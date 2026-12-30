package co.com.plazoleta.model.trazabilidad;

import co.com.plazoleta.model.enums.PedidoEstadoEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Trazabilidad {
    private Long pedidoId;
    private Long clienteId;
    private String clienteCorreo;
    private Instant fecha;
    private PedidoEstadoEnum estadoAnterior;
    private PedidoEstadoEnum estadoNuevo;
    private Long empleadoId;
    private String empleadoCorreo;
}
