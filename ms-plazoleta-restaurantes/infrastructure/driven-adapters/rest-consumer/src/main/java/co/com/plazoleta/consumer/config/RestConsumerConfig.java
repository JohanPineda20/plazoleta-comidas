package co.com.plazoleta.consumer.config;

import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class RestConsumerConfig {

    private final String usuarioUrl;
    private final String notificacionUrl;
    private final String trazabilidadUrl;
    private final AutenticadorGateway autenticadorGateway;

    public RestConsumerConfig(@Value("${api.plazoleta-usuarios.url}") String usuarioUrl,
                              @Value("${api.plazoleta-notificaciones.url}") String notificacionUrl,
                              @Value("${api.plazoleta-trazabilidad.url}") String trazabilidadUrl,
                              AutenticadorGateway autenticadorGateway) {
        this.usuarioUrl = usuarioUrl;
        this.notificacionUrl = notificacionUrl;
        this.trazabilidadUrl = trazabilidadUrl;
        this.autenticadorGateway = autenticadorGateway;
    }

    @Primary
    @Bean
    public RestClient usuarioRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl(usuarioUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .requestInterceptor(((request, body, execution) -> {
                    request.getHeaders().setBearerAuth(autenticadorGateway.obtenerUsuarioAutenticado().getToken());
                    return execution.execute(request, body);
                }))
                .build();
    }

    @Bean
    public RestClient notificacionRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl(notificacionUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .requestInterceptor(((request, body, execution) -> {
                    request.getHeaders().setBearerAuth(autenticadorGateway.obtenerUsuarioAutenticado().getToken());
                    return execution.execute(request, body);
                }))
                .build();
    }

    @Bean
    public RestClient trazabilidadRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl(trazabilidadUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .requestInterceptor(((request, body, execution) -> {
                    request.getHeaders().setBearerAuth(autenticadorGateway.obtenerUsuarioAutenticado().getToken());
                    return execution.execute(request, body);
                }))
                .build();
    }
}