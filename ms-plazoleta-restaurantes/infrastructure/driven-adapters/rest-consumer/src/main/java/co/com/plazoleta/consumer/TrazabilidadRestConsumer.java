package co.com.plazoleta.consumer;

import co.com.plazoleta.model.eventos.CambiarEstadoEvento;
import co.com.plazoleta.model.notificacion.gateways.NotificacionGateway;
import co.com.plazoleta.model.trazabilidad.gateways.TrazabilidadGateway;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Service
public class TrazabilidadRestConsumer extends RestConsumer implements TrazabilidadGateway {

    private static final String NOMBRE_API = "ms-plazoleta-trazabilidad";
    private static final String REGISTRAR_TRAZABILIDAD = "/v1/trazabilidad";

    public TrazabilidadRestConsumer(@Qualifier("trazabilidadRestClient") RestClient notificacionRestClient,
                                    ObjectMapper objectMapper) {
        super(notificacionRestClient, objectMapper, NOMBRE_API);
    }

    @CircuitBreaker(name = NOMBRE_API)
    @Retry(name = "registrarTrazabilidad")
    @Override
    public void registrarTrazabilidad(CambiarEstadoEvento evento) {
        post(REGISTRAR_TRAZABILIDAD, evento);
    }
}