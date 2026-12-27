package co.com.plazoleta.model.notificacion.gateways;

import co.com.plazoleta.model.notificacion.Notificacion;

public interface NotificacionGateway {
    void enviarMensaje(Notificacion notificacion);
}
