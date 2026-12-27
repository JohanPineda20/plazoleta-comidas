package co.com.plazoleta.usecase.notificacion;

import co.com.plazoleta.model.notificacion.Notificacion;
import co.com.plazoleta.model.notificacion.gateways.NotificacionGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EnviarNotificacionUseCase {

    private final NotificacionGateway notificacionGateway;

    public void execute(Notificacion notificacion) {
        notificacionGateway.enviarMensaje(notificacion);
    }
}