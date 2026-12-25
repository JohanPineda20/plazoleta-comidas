package co.com.plazoleta.consumer;

import co.com.plazoleta.consumer.dto.response.HttpResponse;
import co.com.plazoleta.consumer.dto.response.UsuarioResponse;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;

@Service
public class UsuarioRestConsumer extends RestConsumer implements UsuarioGateway {

    private static final String NOMBRE_API = "ms-plazoleta-usuarios";
    private static final String OBTENER_USUARIO_ID = "/v1/usuarios/{usuarioId}";

    public UsuarioRestConsumer(RestClient restClient,
                               ObjectMapper objectMapper) {
        super(restClient, objectMapper, NOMBRE_API);
    }

    @CircuitBreaker(name = NOMBRE_API)
    @Retry(name = "obtenerUsuarioPorId")
    @Override
    public Optional<Usuario> obtenerUsuarioPorId(Long usuarioId) {
        return get(OBTENER_USUARIO_ID, new ParameterizedTypeReference<HttpResponse<UsuarioResponse>>() {}, usuarioId)
                .map(UsuarioResponse::convertirADominio);
    }
}