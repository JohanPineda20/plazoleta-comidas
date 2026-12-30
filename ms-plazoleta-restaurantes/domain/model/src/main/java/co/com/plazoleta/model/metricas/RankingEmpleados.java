package co.com.plazoleta.model.metricas;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RankingEmpleados {
    private Integer id;
    private Long empleadoId;
    private Long pedidosAtendidos;
    private Double promedioMinutos;
}
