package co.com.plazoleta.model.metricas;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class TiempoPedidosEntregado {
    private Long pedidoId;
    private Long empleadoId;
    private Instant fechaCreacion;
    private Instant fechaEntrega;
    private Double duracionMinutos;
}
