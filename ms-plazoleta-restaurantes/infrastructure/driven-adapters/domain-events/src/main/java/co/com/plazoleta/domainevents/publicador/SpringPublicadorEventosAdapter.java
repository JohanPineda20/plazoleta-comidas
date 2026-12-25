package co.com.plazoleta.domainevents.publicador;

import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpringPublicadorEventosAdapter implements PublicadorEventosGateway {

    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public void publicar(Object evento) {
        applicationEventPublisher.publishEvent(evento);
    }
}
