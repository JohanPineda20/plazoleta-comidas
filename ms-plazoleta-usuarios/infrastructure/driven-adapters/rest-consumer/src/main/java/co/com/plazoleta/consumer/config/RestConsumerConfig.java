package co.com.plazoleta.consumer.config;

import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class RestConsumerConfig {

    private final String url;
    private final AutenticadorGateway autenticadorGateway;

    public RestConsumerConfig(@Value("${api.plazoleta-restaurantes.url}") String url, AutenticadorGateway autenticadorGateway) {
        this.url = url;
        this.autenticadorGateway = autenticadorGateway;
    }

    @Bean
    public RestClient getRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl(url)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .requestInterceptor(((request, body, execution) -> {
                    request.getHeaders().setBearerAuth(autenticadorGateway.obtenerUsuarioAutenticado().getToken());
                    return execution.execute(request, body);
                }))
                .build();
    }

}