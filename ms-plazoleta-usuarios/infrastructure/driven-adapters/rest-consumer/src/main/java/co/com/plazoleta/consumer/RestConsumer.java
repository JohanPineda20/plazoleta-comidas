package co.com.plazoleta.consumer;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import co.com.plazoleta.model.excepciones.ServicioExternoReintentableException;
import co.com.plazoleta.model.usuario.gateways.RestauranteGateway;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RestConsumer implements RestauranteGateway {

    private static final String CREAR_EMPLEADO_RESTAURANTE = "/v1/restaurantes/{restauranteId}/empleados";
    private static final String NOMBRE_API = "ms-plazoleta-usuarios";
    private static final Set<Integer> retryableCodes = Set.of(408, 429, 502, 503, 504);

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    @CircuitBreaker(name = "crearEmpleadoEnRestaurante")
    @Retry(name = "crearEmpleadoEnRestaurante")
    @Override
    public void crearEmpleadoEnRestaurante(Long usuarioId, Long restauranteId) {
        try {
            restClient.post()
                .uri(CREAR_EMPLEADO_RESTAURANTE, restauranteId)
                .accept(MediaType.APPLICATION_JSON)
                .body(new CrearEmpleadoRequest(usuarioId))
                .retrieve()
                .toBodilessEntity();
        } catch (ResourceAccessException _) {
            throw ServicioExternoReintentableException.reintentableBuilder()
                    .estado(HttpStatus.SERVICE_UNAVAILABLE.value())
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(MensajesEnum.ERROR_SERVICIO_EXTERNO.getMensaje())
                    .build();
        } catch (RestClientResponseException e) {
            int codigoHttp = e.getStatusCode().value();
            String cuerpo = e.getResponseBodyAsString();

            if (retryableCodes.contains(codigoHttp)) {
                throw ServicioExternoReintentableException.reintentableBuilder()
                        .estado(codigoHttp)
                        .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                        .descripcion(String.format("Error en el servicio %s", NOMBRE_API))
                        .build();
            }

            HttpResponse<Void> errorResponse = parseBusinessError(cuerpo);
            if (errorResponse != null) {
                throw ServicioExternoException.builder()
                        .estado(codigoHttp)
                        .codigo(errorResponse.codigo())
                        .descripcion(errorResponse.descripcion())
                        .campos(errorResponse.campos())
                        .build();
            }

            throw ServicioExternoException.builder()
                    .estado(codigoHttp)
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(String.format("Error inesperado en el servicio %s: %s", NOMBRE_API, cuerpo))
                    .build();
        }
    }

    private HttpResponse<Void> parseBusinessError(String cuerpo) {
        if (cuerpo == null || cuerpo.isBlank()) {
            return null;
        }

        HttpResponse<Void> errorResponse = objectMapper.readValue(cuerpo, new TypeReference<>() {});

        if (errorResponse == null || errorResponse.codigo() == null) {
            return null;
        }

        return errorResponse;
    }
}