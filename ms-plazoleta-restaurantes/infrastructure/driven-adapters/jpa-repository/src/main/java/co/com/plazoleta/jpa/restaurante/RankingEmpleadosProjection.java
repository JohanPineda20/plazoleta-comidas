package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.metricas.RankingEmpleados;

public interface RankingEmpleadosProjection {
    Long getEmpleadoId();
    Long getPedidosAtendidos();
    Double getPromedioMinutos();

    default RankingEmpleados convertirADominio(int ranking) {
        return new RankingEmpleados(
                ranking,
                getEmpleadoId(),
                getPedidosAtendidos(),
                getPromedioMinutos()
        );
    }
}
