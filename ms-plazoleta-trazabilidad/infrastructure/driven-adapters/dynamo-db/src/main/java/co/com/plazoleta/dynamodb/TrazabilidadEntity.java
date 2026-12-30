package co.com.plazoleta.dynamodb;

import co.com.plazoleta.model.enums.PedidoEstadoEnum;
import co.com.plazoleta.model.trazabilidad.Trazabilidad;
import lombok.Data;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

import java.time.Instant;

@Data
@DynamoDbBean
public class TrazabilidadEntity {

    private Long pedidoId;
    private Instant fecha;
    private Long clienteId;
    private String clienteCorreo;
    private String estadoAnterior;
    private String estadoNuevo;
    private Long empleadoId;
    private String empleadoCorreo;

    public TrazabilidadEntity() {
    }

    public TrazabilidadEntity(Trazabilidad trazabilidad) {
        this.pedidoId = trazabilidad.getPedidoId();
        this.fecha = trazabilidad.getFecha();
        this.clienteId = trazabilidad.getClienteId();
        this.clienteCorreo = trazabilidad.getClienteCorreo();
        this.estadoAnterior = trazabilidad.getEstadoAnterior() != null
                ? trazabilidad.getEstadoAnterior().name()
                : null;
        this.estadoNuevo = trazabilidad.getEstadoNuevo().name();
        this.empleadoId = trazabilidad.getEmpleadoId();
        this.empleadoCorreo = trazabilidad.getEmpleadoCorreo();
    }

    public Trazabilidad convertirADominio() {
        return new Trazabilidad(
                pedidoId,
                clienteId,
                clienteCorreo,
                fecha,
                estadoAnterior != null ? PedidoEstadoEnum.valueOf(estadoAnterior) : null,
                PedidoEstadoEnum.valueOf(estadoNuevo),
                empleadoId,
                empleadoCorreo
        );
    }

    @DynamoDbPartitionKey
    public Long getPedidoId() { return pedidoId; }

    @DynamoDbSortKey
    @DynamoDbSecondarySortKey(indexNames = "clienteId-fecha-idx")
    public Instant getFecha() { return fecha; }

    @DynamoDbSecondaryPartitionKey(indexNames = "clienteId-fecha-idx")
    public Long getClienteId() { return clienteId; }
}