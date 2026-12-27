package co.com.plazoleta.consumer;

import co.com.plazoleta.model.notificacion.gateways.NotificacionGateway;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Service
public class NotificacionRestConsumer extends RestConsumer implements NotificacionGateway {

    private static final String NOMBRE_API = "ms-plazoleta-notificaciones";
    private static final String ENVIAR_NOTIFICACION = "/v1/notificaciones";

    public NotificacionRestConsumer(@Qualifier("notificacionRestClient") RestClient notificacionRestClient,
                                    ObjectMapper objectMapper) {
        super(notificacionRestClient, objectMapper, NOMBRE_API);
    }

    @CircuitBreaker(name = NOMBRE_API)
    @Retry(name = "enviarNotificacion")
    @Override
    public void enviarNotificacion(String telefono, String mensaje) {
        post(ENVIAR_NOTIFICACION, Map.of("telefono", telefono, "mensaje", mensaje));
    }
}