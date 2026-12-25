package co.com.plazoleta.consumer;

import co.com.plazoleta.consumer.dto.response.HttpResponse;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import co.com.plazoleta.model.excepciones.ServicioExternoReintentableException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

@RequiredArgsConstructor
public abstract class RestConsumer {

    private static final Set<Integer> RETRYABLE_CODES = Set.of(408, 429, 502, 503, 504);

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final String nombreApi;

    protected <T> Optional<T> get(String uri, ParameterizedTypeReference<HttpResponse<T>> responseType, Object... uriVariables) {
        return ejecutarPeticion(() -> {
                HttpResponse<T> response = restClient.get()
                        .uri(uri, uriVariables)
                        .accept(MediaType.APPLICATION_JSON)
                        .retrieve()
                        .body(responseType);
                return Optional.ofNullable(response).map(HttpResponse::datos);
        });
    }

    protected void post(String uri, Object body, Object... uriVariables) {
        ejecutarPeticion(() -> {
            restClient.post()
                    .uri(uri, uriVariables)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .toBodilessEntity();
            return null;
        });
    }

    private <T> T ejecutarPeticion(Supplier<T> peticion) {
        try {
            return peticion.get();
        } catch (ResourceAccessException _) {
            throw ServicioExternoReintentableException.reintentableBuilder()
                    .estado(HttpStatus.SERVICE_UNAVAILABLE.value())
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(MensajesEnum.ERROR_SERVICIO_EXTERNO.getMensaje())
                    .build();
        } catch (RestClientResponseException e) {
            int codigoHttp = e.getStatusCode().value();
            String cuerpo = e.getResponseBodyAsString();

            if (RETRYABLE_CODES.contains(codigoHttp)) {
                throw ServicioExternoReintentableException.reintentableBuilder()
                        .estado(codigoHttp)
                        .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                        .descripcion(String.format("Error en el servicio %s", nombreApi))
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
                    .descripcion(String.format("Error inesperado en el servicio %s: %s", nombreApi, cuerpo))
                    .build();
        }
    }

    private HttpResponse<Void> parseBusinessError(String cuerpo) {
        if (cuerpo == null || cuerpo.isBlank()) {
            return null;
        }
        try {
            HttpResponse<Void> errorResponse = objectMapper.readValue(cuerpo, new TypeReference<>() {});
            return (errorResponse != null && errorResponse.codigo() != null) ? errorResponse : null;
        } catch (JacksonException _) {
            return null;
        }
    }
}