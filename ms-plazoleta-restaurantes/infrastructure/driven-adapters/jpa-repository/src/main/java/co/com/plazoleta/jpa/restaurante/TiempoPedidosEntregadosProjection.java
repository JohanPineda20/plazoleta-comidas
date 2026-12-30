package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.metricas.TiempoPedidosEntregado;

import java.time.Instant;

public interface TiempoPedidosEntregadosProjection {
    Long getPedidoId();
    Long getEmpleadoId();
    Instant getFechaCreacion();
    Instant getFechaEntrega();
    Double getDuracionMinutos();

    default TiempoPedidosEntregado convertirADominio() {
        return new TiempoPedidosEntregado(
                getPedidoId(),
                getEmpleadoId(),
                getFechaCreacion(),
                getFechaEntrega(),
                getDuracionMinutos()
        );
    }
}
