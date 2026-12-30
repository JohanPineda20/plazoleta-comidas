package co.com.plazoleta.dynamodb;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import co.com.plazoleta.model.trazabilidad.Trazabilidad;
import co.com.plazoleta.model.trazabilidad.gateways.TrazabilidadGateway;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.*;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;
import software.amazon.awssdk.services.dynamodb.model.DynamoDbException;

import java.util.List;

@Slf4j
@Repository
public class DynamoDBTrazabilidadAdapter implements TrazabilidadGateway {

    private final DynamoDbTable<TrazabilidadEntity> tabla;

    public DynamoDBTrazabilidadAdapter(DynamoDbEnhancedClient enhancedClient) {
        this.tabla = enhancedClient.table("trazabilidad-pedidos", TableSchema.fromClass(TrazabilidadEntity.class));
    }

    @Override
    public void registrarTrazabilidad(Trazabilidad trazabilidad) {
        try {
            tabla.putItem(new TrazabilidadEntity(trazabilidad));
            log.info("Trazabilidad guardada en DynamoDB para pedido {}", trazabilidad.getPedidoId());
        } catch (DynamoDbException e) {
            log.error("Error guardando trazabilidad en DynamoDB: {}", e.getMessage());
            throw ServicioExternoException.builder()
                    .estado(e.statusCode())
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(MensajesEnum.ERROR_SERVICIO_EXTERNO.getMensaje())
                    .build();
        }
    }

    @Override
    public List<Trazabilidad> obtenerTrazabilidadesPorCliente(Long clienteId) {
        DynamoDbIndex<TrazabilidadEntity> indiceCliente = tabla.index("clienteId-fecha-idx");

        QueryConditional condicion = QueryConditional.keyEqualTo(
                Key.builder().partitionValue(clienteId).build()
        );

        return indiceCliente.query(condicion)
                .stream()
                .flatMap(page -> page.items().stream())
                .map(TrazabilidadEntity::convertirADominio)
                .toList();
    }
}