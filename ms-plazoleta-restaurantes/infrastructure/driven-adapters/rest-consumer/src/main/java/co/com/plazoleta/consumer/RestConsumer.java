package co.com.plazoleta.consumer;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import co.com.plazoleta.model.excepciones.ServicioExternoReintentableException;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RestConsumer implements UsuarioGateway {

    private static final String OBTENER_USUARIO_ID = "/v1/usuarios/{usuarioId}";
    private static final String NOMBRE_API = "ms-plazoleta-usuarios";
    private static final Set<Integer> retryableCodes = Set.of(408, 429, 502, 503, 504);

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    @CircuitBreaker(name = "obtenerUsuarioPorId")
    @Retry(name = "obtenerUsuarioPorId")
    @Override
    public Optional<Usuario> obtenerUsuarioPorId(Long usuarioId) {
        try {
            HttpResponse<UsuarioResponse> response = restClient.get()
                    .uri(OBTENER_USUARIO_ID, usuarioId)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            return Optional.ofNullable(response)
                    .map(HttpResponse::datos)
                    .map(UsuarioResponse::convertirADominio);
        } catch (CallNotPermittedException _) {
            throw new ServicioExternoException(HttpStatus.SERVICE_UNAVAILABLE.value(), MensajesEnum.ERROR_SERVICIO_EXTERNO);
        } catch (ResourceAccessException _) {
            throw ServicioExternoReintentableException.reintentableBuilder()
                    .estado(HttpStatus.SERVICE_UNAVAILABLE.value())
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(MensajesEnum.ERROR_SERVICIO_EXTERNO.getMensaje())
                    .build();
        } catch (HttpClientErrorException.NotFound _) {
            return Optional.empty();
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